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
import defpackage.at0;
import defpackage.b56;
import defpackage.b92;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.d76;
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.l46;
import defpackage.mg1;
import defpackage.nc0;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.v54;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimefenixProvider implements Provider {
    public static final AnimefenixProvider INSTANCE;
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final AnimefenixService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface AnimefenixService {
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {283}, m = "getEpisodesBySeason")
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
            return AnimefenixProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {169}, m = "getGenre")
    public static final class C00981 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00981(qj0<? super C00981> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {83}, m = "getHome")
    public static final class C00991 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00991(qj0<? super C00991> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider$getHome$2", f = "AnimefenixProvider.kt", l = {91, MlKitException.NOT_ENOUGH_SPACE, 109}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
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

        /* JADX WARN: Code duplicated, block: B:26:0x00aa A[Catch: Exception -> 0x00e1, LOOP:0: B:24:0x00a4->B:26:0x00aa, LOOP_END, TryCatch #6 {Exception -> 0x00e1, blocks: (B:23:0x0086, B:24:0x00a4, B:26:0x00aa, B:28:0x00e4, B:30:0x00ea), top: B:68:0x0086 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00ea A[Catch: Exception -> 0x00e1, TRY_LEAVE, TryCatch #6 {Exception -> 0x00e1, blocks: (B:23:0x0086, B:24:0x00a4, B:26:0x00aa, B:28:0x00e4, B:30:0x00ea), top: B:68:0x0086 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x010c  */
        /* JADX WARN: Code duplicated, block: B:37:0x010d A[Catch: Exception -> 0x012d, PHI: r2 r4 r5
  0x010d: PHI (r2v12 java.util.List) = (r2v7 java.util.List), (r2v18 java.util.List) binds: [B:35:0x010a, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r4v4 java.lang.Object) = (r4v1 java.lang.Object), (r4v11 java.lang.Object) binds: [B:35:0x010a, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r5v17 at0) = (r5v4 at0), (r5v21 at0) binds: [B:35:0x010a, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {Exception -> 0x012d, blocks: (B:37:0x010d, B:39:0x0122, B:34:0x00fe), top: B:64:0x00fe }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0122 A[Catch: Exception -> 0x012d, TRY_LEAVE, TryCatch #4 {Exception -> 0x012d, blocks: (B:37:0x010d, B:39:0x0122, B:34:0x00fe), top: B:64:0x00fe }] */
        /* JADX WARN: Code duplicated, block: B:46:0x013e  */
        /* JADX WARN: Code duplicated, block: B:49:0x0154 A[Catch: Exception -> 0x0160, TRY_LEAVE, TryCatch #0 {Exception -> 0x0160, blocks: (B:8:0x001a, B:47:0x013f, B:49:0x0154), top: B:56:0x001a }] */
        /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            at0 at0VarA;
            at0 at0Var;
            at0 at0Var2;
            List list;
            Object objT;
            at0 at0Var3;
            Object objL;
            ArrayList arrayList;
            Object objL2;
            List list2;
            at0 at0Var4;
            List shows;
            List shows2;
            tk0 tk0Var = tk0.R;
            int i = this.label;
            if (i == 0) {
                o56.d(obj);
                sk0 sk0Var = (sk0) this.L$0;
                bt0 bt0VarA = l46.a(sk0Var, null, new AnimefenixProvider$getHome$2$premieres2025Deferred$1(null), 3);
                at0VarA = l46.a(sk0Var, null, new AnimefenixProvider$getHome$2$premieres2024Deferred$1(null), 3);
                bt0 bt0VarA2 = l46.a(sk0Var, null, new AnimefenixProvider$getHome$2$premieres2023Deferred$1(null), 3);
                ArrayList arrayList2 = new ArrayList();
                try {
                    this.L$0 = at0VarA;
                    this.L$1 = bt0VarA2;
                    this.L$2 = arrayList2;
                    this.label = 1;
                    objT = bt0VarA.t(this);
                    if (objT != tk0Var) {
                        at0Var3 = bt0VarA2;
                        list = arrayList2;
                        AnimefenixProvider animefenixProvider = AnimefenixProvider.INSTANCE;
                        f11 f11VarA0 = ((bx0) objT).a0(".grid-animes li article");
                        xv1.e(f11VarA0, "select(...)");
                        List<TvShow> shows3 = animefenixProvider.parseShows(f11VarA0);
                        arrayList = new ArrayList(kc0.B(shows3, 10));
                        for (TvShow tvShow : shows3) {
                            arrayList.add(TvShow.copy$default(tvShow, null, null, null, null, null, null, null, null, null, tvShow.getPoster(), null, null, null, null, null, null, false, 130559, null));
                        }
                        if (!arrayList.isEmpty()) {
                            list.add(new Category("", ic0.p0(arrayList, 10)));
                        }
                        at0Var = at0Var3;
                        this.L$0 = at0Var;
                        this.L$1 = list;
                        this.L$2 = null;
                        this.label = 2;
                        objL = at0VarA.L(this);
                        if (objL == tk0Var) {
                            AnimefenixProvider animefenixProvider2 = AnimefenixProvider.INSTANCE;
                            f11 f11VarA1 = ((bx0) objL).a0(".grid-animes li article");
                            xv1.e(f11VarA1, "select(...)");
                            shows = animefenixProvider2.parseShows(f11VarA1);
                            if (!shows.isEmpty()) {
                                list.add(new Category("Estrenos 2024", shows));
                            }
                            this.L$0 = list;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 3;
                            objL2 = at0Var.L(this);
                            if (objL2 != tk0Var) {
                                list2 = list;
                                AnimefenixProvider animefenixProvider3 = AnimefenixProvider.INSTANCE;
                                f11 f11VarA2 = ((bx0) objL2).a0(".grid-animes li article");
                                xv1.e(f11VarA2, "select(...)");
                                shows2 = animefenixProvider3.parseShows(f11VarA2);
                                if (!shows2.isEmpty()) {
                                    return list2;
                                }
                                list2.add(new Category("Estrenos 2023", shows2));
                                return list2;
                            }
                        }
                    }
                } catch (Exception unused) {
                    at0Var = bt0VarA2;
                    at0Var2 = at0VarA;
                    list = arrayList2;
                    at0VarA = at0Var2;
                    this.L$0 = at0Var;
                    this.L$1 = list;
                    this.L$2 = null;
                    this.label = 2;
                    objL = at0VarA.L(this);
                    if (objL == tk0Var) {
                        AnimefenixProvider animefenixProvider4 = AnimefenixProvider.INSTANCE;
                        f11 f11VarA3 = ((bx0) objL).a0(".grid-animes li article");
                        xv1.e(f11VarA3, "select(...)");
                        shows = animefenixProvider4.parseShows(f11VarA3);
                        if (!shows.isEmpty()) {
                            list.add(new Category("Estrenos 2024", shows));
                        }
                        this.L$0 = list;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        objL2 = at0Var.L(this);
                        if (objL2 != tk0Var) {
                            list2 = list;
                            AnimefenixProvider animefenixProvider5 = AnimefenixProvider.INSTANCE;
                            f11 f11VarA4 = ((bx0) objL2).a0(".grid-animes li article");
                            xv1.e(f11VarA4, "select(...)");
                            shows2 = animefenixProvider5.parseShows(f11VarA4);
                            if (!shows2.isEmpty()) {
                                return list2;
                            }
                            list2.add(new Category("Estrenos 2023", shows2));
                            return list2;
                        }
                    }
                    return tk0Var;
                }
                return tk0Var;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) this.L$0;
                    try {
                        o56.d(obj);
                        objL2 = obj;
                        AnimefenixProvider animefenixProvider6 = AnimefenixProvider.INSTANCE;
                        f11 f11VarA5 = ((bx0) objL2).a0(".grid-animes li article");
                        xv1.e(f11VarA5, "select(...)");
                        shows2 = animefenixProvider6.parseShows(f11VarA5);
                        if (!shows2.isEmpty()) {
                            return list2;
                        }
                        list2.add(new Category("Estrenos 2023", shows2));
                        return list2;
                    } catch (Exception unused2) {
                        return list2;
                    }
                }
                list = (List) this.L$1;
                at0Var4 = (at0) this.L$0;
                try {
                    o56.d(obj);
                    at0Var = at0Var4;
                    objL = obj;
                    AnimefenixProvider animefenixProvider7 = AnimefenixProvider.INSTANCE;
                    f11 f11VarA6 = ((bx0) objL).a0(".grid-animes li article");
                    xv1.e(f11VarA6, "select(...)");
                    shows = animefenixProvider7.parseShows(f11VarA6);
                    if (!shows.isEmpty()) {
                        list.add(new Category("Estrenos 2024", shows));
                    }
                } catch (Exception unused3) {
                    at0Var = at0Var4;
                }
                try {
                    this.L$0 = list;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    objL2 = at0Var.L(this);
                    if (objL2 != tk0Var) {
                        list2 = list;
                        AnimefenixProvider animefenixProvider8 = AnimefenixProvider.INSTANCE;
                        f11 f11VarA7 = ((bx0) objL2).a0(".grid-animes li article");
                        xv1.e(f11VarA7, "select(...)");
                        shows2 = animefenixProvider8.parseShows(f11VarA7);
                        if (!shows2.isEmpty()) {
                            return list2;
                        }
                        list2.add(new Category("Estrenos 2023", shows2));
                        return list2;
                    }
                    return tk0Var;
                } catch (Exception unused4) {
                    return list;
                }
            }
            list = (List) this.L$2;
            at0Var = (at0) this.L$1;
            at0Var2 = (at0) this.L$0;
            try {
                o56.d(obj);
                at0VarA = at0Var2;
                at0Var3 = at0Var;
                objT = obj;
                try {
                    AnimefenixProvider animefenixProvider9 = AnimefenixProvider.INSTANCE;
                    f11 f11VarA8 = ((bx0) objT).a0(".grid-animes li article");
                    xv1.e(f11VarA8, "select(...)");
                    List<TvShow> shows4 = animefenixProvider9.parseShows(f11VarA8);
                    arrayList = new ArrayList(kc0.B(shows4, 10));
                    while (r5.hasNext()) {
                        arrayList.add(TvShow.copy$default(tvShow, null, null, null, null, null, null, null, null, null, tvShow.getPoster(), null, null, null, null, null, null, false, 130559, null));
                    }
                    if (!arrayList.isEmpty()) {
                        list.add(new Category("", ic0.p0(arrayList, 10)));
                    }
                    at0Var = at0Var3;
                } catch (Exception unused5) {
                    at0Var = at0Var3;
                    at0Var2 = at0VarA;
                    at0VarA = at0Var2;
                }
            } catch (Exception unused6) {
                at0VarA = at0Var2;
                this.L$0 = at0Var;
                this.L$1 = list;
                this.L$2 = null;
                this.label = 2;
                objL = at0VarA.L(this);
                if (objL == tk0Var) {
                    AnimefenixProvider animefenixProvider10 = AnimefenixProvider.INSTANCE;
                    f11 f11VarA9 = ((bx0) objL).a0(".grid-animes li article");
                    xv1.e(f11VarA9, "select(...)");
                    shows = animefenixProvider10.parseShows(f11VarA9);
                    if (!shows.isEmpty()) {
                        list.add(new Category("Estrenos 2024", shows));
                    }
                    this.L$0 = list;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    objL2 = at0Var.L(this);
                    if (objL2 != tk0Var) {
                        list2 = list;
                        AnimefenixProvider animefenixProvider11 = AnimefenixProvider.INSTANCE;
                        f11 f11VarA10 = ((bx0) objL2).a0(".grid-animes li article");
                        xv1.e(f11VarA10, "select(...)");
                        shows2 = animefenixProvider11.parseShows(f11VarA10);
                        if (!shows2.isEmpty()) {
                            return list2;
                        }
                        list2.add(new Category("Estrenos 2023", shows2));
                        return list2;
                    }
                }
                return tk0Var;
            }
            try {
                this.L$0 = at0Var;
                this.L$1 = list;
                this.L$2 = null;
                this.label = 2;
                objL = at0VarA.L(this);
                if (objL == tk0Var) {
                    AnimefenixProvider animefenixProvider12 = AnimefenixProvider.INSTANCE;
                    f11 f11VarA11 = ((bx0) objL).a0(".grid-animes li article");
                    xv1.e(f11VarA11, "select(...)");
                    shows = animefenixProvider12.parseShows(f11VarA11);
                    if (!shows.isEmpty()) {
                        list.add(new Category("Estrenos 2024", shows));
                    }
                    this.L$0 = list;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    objL2 = at0Var.L(this);
                    if (objL2 != tk0Var) {
                        list2 = list;
                        AnimefenixProvider animefenixProvider13 = AnimefenixProvider.INSTANCE;
                        f11 f11VarA12 = ((bx0) objL2).a0(".grid-animes li article");
                        xv1.e(f11VarA12, "select(...)");
                        shows2 = animefenixProvider13.parseShows(f11VarA12);
                        if (!shows2.isEmpty()) {
                            return list2;
                        }
                        list2.add(new Category("Estrenos 2023", shows2));
                        return list2;
                    }
                }
            } catch (Exception unused7) {
                at0Var4 = at0Var;
                at0Var = at0Var4;
            }
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {180}, m = "getMovie")
    public static final class C01001 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01001(qj0<? super C01001> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {160}, m = "getMovies")
    public static final class C01011 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01011(qj0<? super C01011> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {292, 298}, m = "getServers")
    public static final class C01021 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01021(qj0<? super C01021> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {200, 230}, m = "getTvShow")
    public static final class C01031 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C01031(qj0<? super C01031> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$2", f = "AnimefenixProvider.kt", l = {262}, m = "invokeSuspend")
    public static final class C01042 extends v54 implements rf1 {
        final /* synthetic */ List<Episode> $episodes;
        final /* synthetic */ String $id;
        final /* synthetic */ String $slug;
        final /* synthetic */ List<String> $startValues;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01042(List<String> list, String str, String str2, List<Episode> list2, qj0<? super C01042> qj0Var) {
            super(2, qj0Var);
            this.$startValues = list;
            this.$id = str;
            this.$slug = str2;
            this.$episodes = list2;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            C01042 c01042 = new C01042(this.$startValues, this.$id, this.$slug, this.$episodes, qj0Var);
            c01042.L$0 = obj;
            return c01042;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super pu4> qj0Var) {
            return ((C01042) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x006d  */
        /* JADX WARN: Code duplicated, block: B:17:0x0081 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0082  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0082 -> B:19:0x0083). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.nr
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                tk0 r0 = defpackage.tk0.R
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r10.L$2
                java.util.Collection r1 = (java.util.Collection) r1
                java.lang.Object r3 = r10.L$1
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r10.L$0
                java.util.Collection r4 = (java.util.Collection) r4
                defpackage.o56.d(r11)
                goto L83
            L19:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L21:
                defpackage.o56.d(r11)
                java.lang.Object r11 = r10.L$0
                sk0 r11 = (defpackage.sk0) r11
                java.util.List<java.lang.String> r1 = r10.$startValues
                java.lang.String r3 = r10.$id
                java.lang.String r4 = r10.$slug
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r7 = defpackage.kc0.B(r1, r6)
                r5.<init>(r7)
                java.util.Iterator r1 = r1.iterator()
            L3d:
                boolean r7 = r1.hasNext()
                if (r7 == 0) goto L58
                java.lang.Object r7 = r1.next()
                java.lang.String r7 = (java.lang.String) r7
                com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1 r8 = new com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1
                r9 = 0
                r8.<init>(r3, r4, r7, r9)
                r7 = 3
                bt0 r7 = defpackage.l46.a(r11, r9, r8, r7)
                r5.add(r7)
                goto L3d
            L58:
                java.util.ArrayList r11 = new java.util.ArrayList
                int r1 = defpackage.kc0.B(r5, r6)
                r11.<init>(r1)
                java.util.Iterator r1 = r5.iterator()
                r3 = r1
                r1 = r11
            L67:
                boolean r11 = r3.hasNext()
                if (r11 == 0) goto L8a
                java.lang.Object r11 = r3.next()
                at0 r11 = (defpackage.at0) r11
                r10.L$0 = r1
                r10.L$1 = r3
                r10.L$2 = r1
                r10.label = r2
                java.lang.Object r11 = r11.L(r10)
                if (r11 != r0) goto L82
                return r0
            L82:
                r4 = r1
            L83:
                java.util.List r11 = (java.util.List) r11
                r1.add(r11)
                r1 = r4
                goto L67
            L8a:
                java.util.List r1 = (java.util.List) r1
                java.util.List<com.streamflixreborn.streamflix.models.Episode> r11 = r10.$episodes
                java.util.Iterator r0 = r1.iterator()
            L92:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto La2
                java.lang.Object r1 = r0.next()
                java.util.List r1 = (java.util.List) r1
                r11.addAll(r1)
                goto L92
            La2:
                pu4 r11 = defpackage.pu4.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimefenixProvider.C01042.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {151}, m = "getTvShows")
    public static final class C01051 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01051(qj0<? super C01051> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimefenixProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider", f = "AnimefenixProvider.kt", l = {142}, m = "search")
    public static final class C01061 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01061(qj0<? super C01061> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimefenixProvider.this.search(null, 0, this);
        }
    }

    static {
        AnimefenixProvider animefenixProvider = new AnimefenixProvider();
        INSTANCE = animefenixProvider;
        name = "Animefenix";
        baseUrl = "https://animefenix2.tv";
        language = TranslateLanguage.SPANISH;
        logo = "https://animefenix2.tv/themes/fenix-neo/images/AveFenix.png";
        ut2 okHttpClient = animefenixProvider.getOkHttpClient();
        client = okHttpClient;
        r74 r74Var = new r74(21);
        r74Var.w(animefenixProvider.getBaseUrl());
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(okHttpClient);
        service = (AnimefenixService) r74Var.z().b(AnimefenixService.class);
    }

    private AnimefenixProvider() {
    }

    private final ut2 getOkHttpClient() {
        tt2 tt2VarA = ae3.a();
        tt2VarA.k = new dz(new File("cacheDir", "okhttpcache"));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        return t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Movie> parseMovies(List<? extends c11> list) {
        String strH;
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var : list) {
            c11 c11VarB0 = c11Var.b0("a");
            Object movie = null;
            if (c11VarB0 != null) {
                c11 c11VarB1 = c11Var.b0(".main-img img");
                String strH2 = c11VarB0.h("href");
                xv1.e(strH2, "attr(...)");
                c11 c11VarB2 = c11Var.b0("p:not(.gray)");
                String strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                if (strD0 == null) {
                    strD0 = "";
                }
                String str = strD0;
                if (c11VarB1 != null && (strH = c11VarB1.h("data-src")) != null) {
                    if (strH.length() == 0) {
                        strH = c11VarB1.h("src");
                    }
                    movie = strH;
                }
                movie = new Movie(strH2, str, null, null, null, null, null, null, movie, null, null, null, null, null, null, null, false, 130812, null);
            }
            if (movie != null) {
                arrayList.add(movie);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TvShow> parseShows(List<? extends c11> list) {
        ArrayList arrayList = new ArrayList();
        for (c11 c11Var : list) {
            c11 c11VarB0 = c11Var.b0("a");
            if (c11VarB0 == null) {
                c11VarB0 = c11Var;
            }
            c11 c11VarB1 = c11Var.b0("h3, p:not(.gray)");
            c11 c11VarB2 = c11Var.b0("img");
            String strH = c11VarB0.h("href");
            xv1.e(strH, "attr(...)");
            String strH2 = null;
            String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
            if (strD0 == null) {
                strD0 = "";
            }
            String str = strD0;
            if (c11VarB2 != null) {
                strH2 = c11VarB2.h("data-src");
                if (strH2.length() == 0) {
                    strH2 = c11VarB2.h("src");
                }
            }
            arrayList.add(new TvShow(strH, str, null, null, null, null, null, null, strH2, null, null, null, null, null, null, null, null, false, 261884, null));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        List<Episode> episodes;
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
        Object tvShow = anonymousClass1.result;
        Object obj = tk0.R;
        int i2 = anonymousClass1.label;
        j21 j21Var = j21.R;
        try {
            if (i2 == 0) {
                o56.d(tvShow);
                anonymousClass1.label = 1;
                tvShow = getTvShow(str, anonymousClass1);
                if (tvShow == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(tvShow);
            }
            Season season = (Season) ic0.V(((TvShow) tvShow).getSeasons());
            return (season == null || (episodes = season.getEpisodes()) == null) ? j21Var : episodes;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C00981 c00981;
        AnimefenixProvider animefenixProvider;
        String string;
        String strX;
        if (qj0Var instanceof C00981) {
            c00981 = (C00981) qj0Var;
            int i2 = c00981.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00981.label = i2 - Integer.MIN_VALUE;
            } else {
                c00981 = new C00981(qj0Var);
            }
        } else {
            c00981 = new C00981(qj0Var);
        }
        Object page = c00981.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00981.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                AnimefenixService animefenixService = service;
                String str2 = getBaseUrl() + "/directorio/anime?genero=" + str + "&p=" + i;
                c00981.L$0 = this;
                c00981.L$1 = str;
                c00981.label = 1;
                page = animefenixService.getPage(str2, c00981);
                if (page == tk0Var) {
                    return tk0Var;
                }
                animefenixProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c00981.L$1;
                animefenixProvider = (AnimefenixProvider) c00981.L$0;
                o56.d(page);
            }
            bx0 bx0Var = (bx0) page;
            f11 f11VarA0 = bx0Var.a0(".grid-animes li article");
            xv1.e(f11VarA0, "select(...)");
            List<TvShow> shows = animefenixProvider.parseShows(f11VarA0);
            c11 c11VarB0 = bx0Var.b0("h1.text-4xl");
            if (c11VarB0 == null || (strX = c11VarB0.X()) == null || (string = c24.p0(strX).toString()) == null) {
                string = "Género";
            }
            return new Genre(str, string, shows);
        } catch (Exception unused) {
            return new Genre(str, "Error", j21.R);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C00991 c00991;
        if (qj0Var instanceof C00991) {
            c00991 = (C00991) qj0Var;
            int i = c00991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00991.label = i - Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(qj0Var);
            }
        } else {
            c00991 = new C00991(qj0Var);
        }
        Object objB = c00991.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00991.label;
        try {
            if (i2 == 0) {
                o56.d(objB);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c00991.label = 1;
                objB = e86.b(anonymousClass2, c00991);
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
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01001 c01001;
        String str2;
        String str3;
        String str4 = str;
        if (qj0Var instanceof C01001) {
            c01001 = (C01001) qj0Var;
            int i = c01001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01001.label = i - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(qj0Var);
            }
        } else {
            c01001 = new C01001(qj0Var);
        }
        Object page = c01001.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01001.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                AnimefenixService animefenixService = service;
                c01001.L$0 = str4;
                c01001.label = 1;
                page = animefenixService.getPage(str4, c01001);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c01001.L$0;
                o56.d(page);
            }
            String str5 = str4;
            try {
                bx0 bx0Var = (bx0) page;
                c11 c11VarB0 = bx0Var.b0("h1.text-4xl");
                String strX = c11VarB0 != null ? c11VarB0.X() : null;
                if (strX == null) {
                    strX = "";
                }
                String str6 = strX;
                c11 c11VarB1 = bx0Var.b0("#anime_image");
                if (c11VarB1 != null) {
                    String strH = c11VarB1.h("data-src");
                    if (strH.length() == 0) {
                        strH = c11VarB1.h("src");
                    }
                    str3 = strH;
                } else {
                    str3 = null;
                }
                c11 c11VarB2 = bx0Var.b0(".mb-6 p.text-gray-300");
                String strD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                f11 f11VarA0 = bx0Var.a0("a.bg-gray-800");
                xv1.e(f11VarA0, "select(...)");
                ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                int size = f11VarA0.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var = (c11) obj;
                    String strH2 = c11Var.h("href");
                    xv1.e(strH2, "attr(...)");
                    String strH0 = c24.h0(strH2, "/");
                    String strD1 = c11Var.d0();
                    xv1.e(strD1, "text(...)");
                    arrayList.add(new Genre(strH0, strD1, null, 4, null));
                }
                return new Movie(str5, str6, strD0, null, null, null, null, null, str3, null, null, null, arrayList, null, null, null, false, 126712, null);
            } catch (Exception unused) {
                str2 = str5;
                return new Movie(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 131068, null);
            }
        } catch (Exception unused2) {
            str2 = str4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C01011 c01011;
        AnimefenixProvider animefenixProvider;
        if (qj0Var instanceof C01011) {
            c01011 = (C01011) qj0Var;
            int i2 = c01011.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01011.label = i2 - Integer.MIN_VALUE;
            } else {
                c01011 = new C01011(qj0Var);
            }
        } else {
            c01011 = new C01011(qj0Var);
        }
        Object page = c01011.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01011.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                AnimefenixService animefenixService = service;
                String str = getBaseUrl() + "/directorio/anime?tipo=2&p=" + i;
                c01011.L$0 = this;
                c01011.label = 1;
                page = animefenixService.getPage(str, c01011);
                if (page == tk0Var) {
                    return tk0Var;
                }
                animefenixProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animefenixProvider = (AnimefenixProvider) c01011.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0(".grid-animes li article");
            xv1.e(f11VarA0, "select(...)");
            return animefenixProvider.parseMovies(f11VarA0);
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Esta función no está disponible en AnimeFenix");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
    
        if (r15 == r1) goto L34;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r13, com.streamflixreborn.streamflix.models.Video.Type r14, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r15) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimefenixProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01d2 A[Catch: Exception -> 0x01db, TryCatch #0 {Exception -> 0x01db, blocks: (B:72:0x01cb, B:74:0x01d2, B:76:0x01de), top: B:80:0x01cb }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C01031 c01031;
        String str2;
        String str3;
        String str4;
        String str5;
        List listP;
        String str6;
        List list;
        String str7;
        List list2;
        String str8;
        String str9;
        String str10 = str;
        if (qj0Var instanceof C01031) {
            c01031 = (C01031) qj0Var;
            int i = c01031.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01031.label = i - Integer.MIN_VALUE;
            } else {
                c01031 = new C01031(qj0Var);
            }
        } else {
            c01031 = new C01031(qj0Var);
        }
        Object page = c01031.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01031.label;
        try {
            try {
                if (i2 == 0) {
                    o56.d(page);
                    AnimefenixService animefenixService = service;
                    c01031.L$0 = str10;
                    c01031.label = 1;
                    page = animefenixService.getPage(str10, c01031);
                    if (page != tk0Var) {
                    }
                    return tk0Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) c01031.L$5;
                    List list3 = (List) c01031.L$4;
                    str9 = (String) c01031.L$3;
                    String str11 = (String) c01031.L$2;
                    str6 = (String) c01031.L$1;
                    String str12 = (String) c01031.L$0;
                    try {
                        o56.d(page);
                        str7 = str12;
                        list = list3;
                        str8 = str11;
                        try {
                            if (list2.size() > 1) {
                                nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$$inlined$sortBy$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                    }
                                });
                            }
                            return new TvShow(str7, str6, str9, null, null, null, null, null, str8, null, null, null, v66.p(new Season(str7, 1, "Episodios", null, null, list2, 24, null)), list, null, null, null, false, 249592, null);
                        } catch (Exception unused) {
                            str2 = str7;
                            return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
                        }
                    } catch (Exception unused2) {
                        str2 = str12;
                        return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
                    }
                }
                str10 = (String) c01031.L$0;
                o56.d(page);
                bx0 bx0Var = (bx0) page;
                c11 c11VarB0 = bx0Var.b0("h1.text-4xl");
                String strX = c11VarB0 != null ? c11VarB0.X() : null;
                if (strX == null) {
                    strX = "";
                }
                c11 c11VarB1 = bx0Var.b0("#anime_image");
                if (c11VarB1 != null) {
                    String strH = c11VarB1.h("data-src");
                    if (strH.length() == 0) {
                        strH = c11VarB1.h("src");
                    }
                    str4 = strH;
                } else {
                    str4 = null;
                }
                c11 c11VarB2 = bx0Var.b0("h2:contains(Sinopsis) + p");
                if (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) {
                    c11 c11VarB3 = bx0Var.b0(".mb-6 p.text-gray-300");
                    if (c11VarB3 != null) {
                        String strD0 = c11VarB3.d0();
                        str5 = strD0;
                    } else {
                        str5 = null;
                    }
                } else {
                    str5 = strD0;
                }
                f11 f11VarA0 = bx0Var.a0("a[href*=/directorio/anime?genero=]");
                xv1.e(f11VarA0, "select(...)");
                ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                int size = f11VarA0.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var = (c11) obj;
                    String strH2 = c11Var.h("href");
                    xv1.e(strH2, "attr(...)");
                    String strH0 = c24.h0(strH2, "/");
                    String strD1 = c11Var.d0();
                    xv1.e(strD1, "text(...)");
                    arrayList.add(new Genre(strH0, c24.p0(strD1).toString(), null, 4, null));
                }
                ArrayList arrayList2 = new ArrayList();
                String strH1 = c24.h0(str3, "/");
                f11 f11VarA1 = bx0Var.a0(".episode-navigation button.episode-btn");
                xv1.c(f11VarA1);
                if (f11VarA1.isEmpty()) {
                    listP = v66.p("0");
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = f11VarA1.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = f11VarA1.get(i4);
                        i4++;
                        f11 f11Var = f11VarA1;
                        Pattern patternCompile = Pattern.compile("loadEpisodes\\((\\d+)");
                        xv1.e(patternCompile, "compile(...)");
                        String strH3 = ((c11) obj2).h("onclick");
                        xv1.e(strH3, "attr(...)");
                        Matcher matcher = patternCompile.matcher(strH3);
                        xv1.e(matcher, "matcher(...)");
                        b92 b92VarA = b56.a(matcher, 0, strH3);
                        String str13 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
                        if (str13 != null) {
                            arrayList3.add(str13);
                        }
                        f11VarA1 = f11Var;
                    }
                    listP = ic0.O(arrayList3);
                }
                C01042 c01042 = new C01042(listP, str3, strH1, arrayList2, null);
                c01031.L$0 = str3;
                c01031.L$1 = strX;
                c01031.L$2 = str4;
                c01031.L$3 = str5;
                c01031.L$4 = arrayList;
                c01031.L$5 = arrayList2;
                c01031.label = 2;
                if (e86.b(c01042, c01031) != tk0Var) {
                    str6 = strX;
                    list = arrayList;
                    str7 = str3;
                    list2 = arrayList2;
                    str8 = str4;
                    str9 = str5;
                    if (list2.size() > 1) {
                        nc0.E(list2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                            }
                        });
                    }
                    return new TvShow(str7, str6, str9, null, null, null, null, null, str8, null, null, null, v66.p(new Season(str7, 1, "Episodios", null, null, list2, 24, null)), list, null, null, null, false, 249592, null);
                }
                return tk0Var;
            } catch (Exception unused3) {
                str2 = str3;
                return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
            }
            str3 = str10;
        } catch (Exception unused4) {
            str2 = str10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C01051 c01051;
        AnimefenixProvider animefenixProvider;
        if (qj0Var instanceof C01051) {
            c01051 = (C01051) qj0Var;
            int i2 = c01051.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01051.label = i2 - Integer.MIN_VALUE;
            } else {
                c01051 = new C01051(qj0Var);
            }
        } else {
            c01051 = new C01051(qj0Var);
        }
        Object page = c01051.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01051.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                AnimefenixService animefenixService = service;
                String str = getBaseUrl() + "/directorio/anime?p=" + i;
                c01051.L$0 = this;
                c01051.label = 1;
                page = animefenixService.getPage(str, c01051);
                if (page == tk0Var) {
                    return tk0Var;
                }
                animefenixProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animefenixProvider = (AnimefenixProvider) c01051.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0(".grid-animes li article");
            xv1.e(f11VarA0, "select(...)");
            return animefenixProvider.parseShows(f11VarA0);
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
        C01061 c01061;
        AnimefenixProvider animefenixProvider;
        if (qj0Var instanceof C01061) {
            c01061 = (C01061) qj0Var;
            int i2 = c01061.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01061.label = i2 - Integer.MIN_VALUE;
            } else {
                c01061 = new C01061(qj0Var);
            }
        } else {
            c01061 = new C01061(qj0Var);
        }
        Object page = c01061.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01061.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (c24.J(str)) {
                    return jc0.v(new Genre("1", "Acción", null, 4, null), new Genre("23", "Aventuras", null, 4, null), new Genre("20", "Ciencia Ficción", null, 4, null), new Genre("5", "Comedia", null, 4, null), new Genre("8", "Deportes", null, 4, null), new Genre("38", "Demonios", null, 4, null), new Genre("6", "Drama", null, 4, null), new Genre("11", "Ecchi", null, 4, null), new Genre("2", "Escolares", null, 4, null), new Genre("13", "Fantasía", null, 4, null), new Genre("28", "Harem", null, 4, null), new Genre("24", "Historico", null, 4, null), new Genre("47", "Horror", null, 4, null), new Genre("25", "Infantil", null, 4, null), new Genre("51", "Isekai", null, 4, null), new Genre("29", "Josei", null, 4, null), new Genre("14", "Magia", null, 4, null), new Genre("26", "Artes Marciales", null, 4, null), new Genre("21", "Mecha", null, 4, null), new Genre("22", "Militar", null, 4, null), new Genre("17", "Misterio", null, 4, null), new Genre("36", "Música", null, 4, null), new Genre("30", "Parodia", null, 4, null), new Genre("31", "Policía", null, 4, null), new Genre("18", "Psicológico", null, 4, null), new Genre("10", "Recuentos de la vida", null, 4, null), new Genre("3", "Romance", null, 4, null), new Genre("34", "Samurai", null, 4, null), new Genre("7", "Seinen", null, 4, null), new Genre("4", "Shoujo", null, 4, null), new Genre("9", "Shounen", null, 4, null), new Genre("12", "Sobrenatural", null, 4, null), new Genre("15", "Superpoderes", null, 4, null), new Genre("19", "Suspenso", null, 4, null), new Genre("27", "Terror", null, 4, null), new Genre("39", "Vampiros", null, 4, null), new Genre("40", "Yaoi", null, 4, null), new Genre("37", "Yuri", null, 4, null));
                }
                AnimefenixService animefenixService = service;
                String str2 = getBaseUrl() + "/directorio/anime?q=" + str + "&p=" + i;
                c01061.L$0 = this;
                c01061.label = 1;
                page = animefenixService.getPage(str2, c01061);
                if (page == tk0Var) {
                    return tk0Var;
                }
                animefenixProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animefenixProvider = (AnimefenixProvider) c01061.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0(".grid-animes li article");
            xv1.e(f11VarA0, "select(...)");
            List<TvShow> shows = animefenixProvider.parseShows(f11VarA0);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : shows) {
                if (hashSet.add(((TvShow) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }
}
