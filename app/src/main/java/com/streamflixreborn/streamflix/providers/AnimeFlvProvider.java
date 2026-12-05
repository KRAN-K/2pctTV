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
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.ig5;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.me3;
import defpackage.mg1;
import defpackage.nm3;
import defpackage.o56;
import defpackage.og;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qx1;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ut2;
import defpackage.v54;
import defpackage.v66;
import defpackage.w14;
import defpackage.xv1;
import defpackage.z82;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeFlvProvider implements Provider {
    public static final AnimeFlvProvider INSTANCE;
    private static final String baseUrl;
    private static final ut2 client;
    private static final qx1 json;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final nm3 retrofit;
    private static final AnimeFlvService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface AnimeFlvService {

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getMovies$default(AnimeFlvService animeFlvService, String str, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovies");
                }
                if ((i2 & 1) != 0) {
                    str = "movie";
                }
                return animeFlvService.getMovies(str, i, qj0Var);
            }

            public static /* synthetic */ Object getTvShows$default(AnimeFlvService animeFlvService, String str, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvShows");
                }
                if ((i2 & 1) != 0) {
                    str = "rating";
                }
                return animeFlvService.getTvShows(str, i, qj0Var);
            }
        }

        @mg1("browse")
        Object getGenre(@me3("genre[]") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("browse")
        Object getMovies(@me3("type[]") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("anime/{id}")
        Object getShowDetails(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("browse")
        Object getTvShows(@me3("order") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("browse")
        Object search(@me3("q") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {347}, m = "getEpisodesBySeason")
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
            return AnimeFlvProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {354}, m = "getGenre")
    public static final class C00421 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00421(qj0<? super C00421> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {87}, m = "getHome")
    public static final class C00431 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00431(qj0<? super C00431> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getHome$2", f = "AnimeFlvProvider.kt", l = {95, 113, 136}, m = "invokeSuspend")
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

        /* JADX WARN: Code duplicated, block: B:115:0x0298  */
        /* JADX WARN: Code duplicated, block: B:138:0x033b  */
        /* JADX WARN: Code duplicated, block: B:141:0x0351 A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:143:0x035f A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:144:0x0364  */
        /* JADX WARN: Code duplicated, block: B:146:0x0367  */
        /* JADX WARN: Code duplicated, block: B:147:0x036d A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:149:0x0375 A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:150:0x037a  */
        /* JADX WARN: Code duplicated, block: B:152:0x037d A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:155:0x0388 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:157:0x038b A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:158:0x03a3  */
        /* JADX WARN: Code duplicated, block: B:161:0x03b3 A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:162:0x03b8  */
        /* JADX WARN: Code duplicated, block: B:164:0x03bb  */
        /* JADX WARN: Code duplicated, block: B:165:0x03be  */
        /* JADX WARN: Code duplicated, block: B:168:0x03ea A[Catch: Exception -> 0x0408, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:172:0x03fc A[Catch: Exception -> 0x0408, TRY_LEAVE, TryCatch #9 {Exception -> 0x0408, blocks: (B:9:0x002a, B:139:0x033c, B:141:0x0351, B:143:0x035f, B:168:0x03ea, B:147:0x036d, B:149:0x0375, B:152:0x037d, B:159:0x03a5, B:161:0x03b3, B:166:0x03c0, B:157:0x038b, B:170:0x03f6, B:172:0x03fc), top: B:199:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:183:0x0190 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:193:0x02c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:207:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:209:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:217:0x03ed A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:220:0x02c9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:226:0x0193 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:41:0x0106 A[Catch: Exception -> 0x00e6, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x00e6, blocks: (B:31:0x00e1, B:41:0x0106), top: B:207:0x00e1 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x010b  */
        /* JADX WARN: Code duplicated, block: B:45:0x010e  */
        /* JADX WARN: Code duplicated, block: B:48:0x011a  */
        /* JADX WARN: Code duplicated, block: B:50:0x0125  */
        /* JADX WARN: Code duplicated, block: B:52:0x012b A[Catch: Exception -> 0x011d, TRY_LEAVE, TryCatch #7 {Exception -> 0x011d, blocks: (B:46:0x0113, B:52:0x012b), top: B:195:0x0113 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0143  */
        /* JADX WARN: Code duplicated, block: B:59:0x0153 A[Catch: Exception -> 0x0158, TryCatch #1 {Exception -> 0x0158, blocks: (B:67:0x0190, B:57:0x014d, B:59:0x0153, B:65:0x0166), top: B:183:0x0190 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x015e  */
        /* JADX WARN: Code duplicated, block: B:63:0x0161  */
        /* JADX WARN: Code duplicated, block: B:64:0x0164  */
        /* JADX WARN: Code duplicated, block: B:74:0x01bb A[Catch: Exception -> 0x01c6, TRY_LEAVE, TryCatch #11 {Exception -> 0x01c6, blocks: (B:72:0x01b5, B:74:0x01bb), top: B:203:0x01b5 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x01c6  */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x01eb, code lost:
        
            if (r3 == r1) goto L137;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:157:0x038b, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:52:0x012b, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
        @Override // defpackage.nr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r46) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1033
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeFlvProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {333}, m = "getMovie")
    public static final class C00441 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00441(qj0<? super C00441> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {256}, m = "getMovies")
    public static final class C00451 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00451(qj0<? super C00451> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {386, 395}, m = "getServers")
    public static final class C00461 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00461(qj0<? super C00461> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {275}, m = "getTvShow")
    public static final class C00471 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00471(qj0<? super C00471> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {237}, m = "getTvShows")
    public static final class C00481 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00481(qj0<? super C00481> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeFlvProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeFlvProvider", f = "AnimeFlvProvider.kt", l = {209}, m = "search")
    public static final class C00491 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00491(qj0<? super C00491> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeFlvProvider.this.search(null, 0, this);
        }
    }

    static {
        AnimeFlvProvider animeFlvProvider = new AnimeFlvProvider();
        INSTANCE = animeFlvProvider;
        name = "AnimeFLV";
        baseUrl = "https://www3.animeflv.net";
        language = TranslateLanguage.SPANISH;
        logo = "https://www3.animeflv.net/assets/animeflv/img/logo.png";
        ut2 okHttpClient = animeFlvProvider.getOkHttpClient();
        client = okHttpClient;
        r74 r74Var = new r74(21);
        r74Var.w(animeFlvProvider.getBaseUrl());
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(okHttpClient);
        nm3 nm3VarZ = r74Var.z();
        retrofit = nm3VarZ;
        service = (AnimeFlvService) nm3VarZ.b(AnimeFlvService.class);
        json = ig5.a(AnimeFlvProvider$json$1.INSTANCE);
    }

    private AnimeFlvProvider() {
    }

    private final String getEpisodePoster(String str, String str2) {
        return cd2.B("https://cdn.animeflv.net/screenshots/", str, "/", str2, "/th_3.jpg");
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
        return (season == null || (episodes = season.getEpisodes()) == null) ? j21.R : episodes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C00421 c00421;
        String strQ;
        Object genre;
        String str2;
        Object tvShow;
        String str3 = str;
        if (qj0Var instanceof C00421) {
            c00421 = (C00421) qj0Var;
            int i2 = c00421.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00421.label = i2 - Integer.MIN_VALUE;
            } else {
                c00421 = new C00421(qj0Var);
            }
        } else {
            c00421 = new C00421(qj0Var);
        }
        Object obj = c00421.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00421.label;
        if (i3 == 0) {
            o56.d(obj);
            strQ = k24.q(str3, "-", " ", false);
            if (strQ.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strQ.charAt(0));
                xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                strQ = sc0.e(strQ, 1, "substring(...)", sb);
            }
            try {
                AnimeFlvService animeFlvService = service;
                c00421.L$0 = str3;
                c00421.L$1 = strQ;
                c00421.label = 1;
                genre = animeFlvService.getGenre(str3, i, c00421);
                if (genre == tk0Var) {
                    return tk0Var;
                }
            } catch (Exception unused) {
                return new Genre(str3, strQ, j21.R);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) c00421.L$1;
            String str5 = (String) c00421.L$0;
            try {
                o56.d(obj);
                strQ = str4;
                str3 = str5;
                genre = obj;
            } catch (Exception unused2) {
                strQ = str4;
                str3 = str5;
                return new Genre(str3, strQ, j21.R);
            }
        }
        f11 f11VarA0 = ((bx0) genre).a0("ul.ListAnimes li article");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList();
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB0 = c11Var.b0("div.Description a.Button");
            Object obj3 = null;
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH != null) {
                String strH0 = c24.h0(strH, "/");
                c11 c11VarB1 = c11Var.b0("a h3");
                String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
                if (strD0 == null) {
                    strD0 = "";
                }
                String str6 = strD0;
                c11 c11VarB2 = c11Var.b0("a div.Image figure img");
                String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                c11 c11VarB3 = c11Var.b0("span.Type");
                String strD1 = c11VarB3 != null ? c11VarB3.d0() : null;
                if (strH2 == null || !k24.u(strH2, "http", false)) {
                    if (strH2 != null) {
                        obj3 = INSTANCE.getBaseUrl() + strH2;
                    }
                    str2 = obj3;
                } else {
                    str2 = strH2;
                }
                if (xv1.a(strD1, "Película")) {
                    tvShow = new Movie(strH0, str6, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130812, null);
                } else {
                    tvShow = new TvShow(strH0, str6, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261884, null);
                }
                obj3 = tvShow;
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        return new Genre(str3, strQ, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C00431 c00431;
        if (qj0Var instanceof C00431) {
            c00431 = (C00431) qj0Var;
            int i = c00431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00431.label = i - Integer.MIN_VALUE;
            } else {
                c00431 = new C00431(qj0Var);
            }
        } else {
            c00431 = new C00431(qj0Var);
        }
        Object objB = c00431.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00431.label;
        try {
            if (i2 == 0) {
                o56.d(objB);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c00431.label = 1;
                objB = e86.b(anonymousClass2, c00431);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C00441 c00441;
        if (qj0Var instanceof C00441) {
            c00441 = (C00441) qj0Var;
            int i = c00441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00441.label = i - Integer.MIN_VALUE;
            } else {
                c00441 = new C00441(qj0Var);
            }
        } else {
            c00441 = new C00441(qj0Var);
        }
        Object tvShow = c00441.result;
        Object obj = tk0.R;
        int i2 = c00441.label;
        if (i2 == 0) {
            o56.d(tvShow);
            c00441.label = 1;
            tvShow = getTvShow(str, c00441);
            if (tvShow == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(tvShow);
        }
        TvShow tvShow2 = (TvShow) tvShow;
        String id = tvShow2.getId();
        String title = tvShow2.getTitle();
        String overview = tvShow2.getOverview();
        String poster = tvShow2.getPoster();
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        List list = null;
        j21 j21Var = j21.R;
        return new Movie(id, title, overview, str2, num, str3, str4, tvShow2.getRating(), poster, str5, str6, str7, tvShow2.getGenres(), list, j21Var, j21Var, false, 77432, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C00451 c00451;
        String str;
        if (qj0Var instanceof C00451) {
            c00451 = (C00451) qj0Var;
            int i2 = c00451.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00451.label = i2 - Integer.MIN_VALUE;
            } else {
                c00451 = new C00451(qj0Var);
            }
        } else {
            c00451 = new C00451(qj0Var);
        }
        C00451 c00452 = c00451;
        Object movies$default = c00452.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00452.label;
        try {
            if (i3 == 0) {
                o56.d(movies$default);
                AnimeFlvService animeFlvService = service;
                xv1.e(animeFlvService, "service");
                c00452.label = 1;
                movies$default = AnimeFlvService.DefaultImpls.getMovies$default(animeFlvService, null, i, c00452, 1, null);
                if (movies$default == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(movies$default);
            }
            f11 f11VarA0 = ((bx0) movies$default).a0("ul.ListAnimes li article");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("div.Description a.Button");
                Object objD0 = null;
                String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
                if (strH != null) {
                    c11 c11VarB1 = c11Var.b0("a div.Image figure img");
                    String strH2 = c11VarB1 != null ? c11VarB1.h("src") : null;
                    if (strH2 != null && k24.u(strH2, "http", false)) {
                        str = strH2;
                    } else if (strH2 != null) {
                        strH2 = INSTANCE.getBaseUrl() + strH2;
                        str = strH2;
                    } else {
                        str = null;
                    }
                    String strH0 = c24.h0(strH, "/");
                    c11 c11VarB2 = c11Var.b0("a h3");
                    objD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                    if (objD0 == null) {
                        objD0 = "";
                    }
                    objD0 = new Movie(strH0, objD0, null, null, null, null, null, null, str, null, null, null, null, null, null, null, false, 130812, null);
                }
                if (objD0 != null) {
                    arrayList.add(objD0);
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

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("Not implemented for this provider");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0109, code lost:
    
        if (r15 == r1) goto L46;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r13, com.streamflixreborn.streamflix.models.Video.Type r14, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r15) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeFlvProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C00471 c00471;
        String str2;
        Object obj;
        List list;
        String str3;
        String str4;
        String str5;
        Episode episode;
        String strR;
        String strD0;
        String strD1;
        String str6 = str;
        if (qj0Var instanceof C00471) {
            c00471 = (C00471) qj0Var;
            int i = c00471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00471.label = i - Integer.MIN_VALUE;
            } else {
                c00471 = new C00471(qj0Var);
            }
        } else {
            c00471 = new C00471(qj0Var);
        }
        Object showDetails = c00471.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00471.label;
        try {
            if (i2 == 0) {
                o56.d(showDetails);
                AnimeFlvService animeFlvService = service;
                c00471.L$0 = str6;
                c00471.label = 1;
                showDetails = animeFlvService.getShowDetails(str6, c00471);
                if (showDetails == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str6 = (String) c00471.L$0;
                o56.d(showDetails);
            }
            String str7 = str6;
            try {
                bx0 bx0Var = (bx0) showDetails;
                c11 c11VarB0 = bx0Var.b0("div.Ficha.fchlt div.Container .Title");
                String strD2 = c11VarB0 != null ? c11VarB0.d0() : null;
                if (strD2 == null) {
                    strD2 = "";
                }
                c11 c11VarB1 = bx0Var.b0("div.Description");
                String strU = (c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) ? null : c24.U(strD1, "\"");
                c11 c11VarB2 = bx0Var.b0("div.AnimeCover div.Image figure img");
                String strH = c11VarB2 != null ? c11VarB2.h("src") : null;
                c11 c11VarB3 = bx0Var.b0("span.vtprmd#votes_prmd");
                Double dG = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) ? null : i24.g(strD0);
                f11 f11VarA0 = bx0Var.a0("nav.Nvgnrs a");
                xv1.e(f11VarA0, "select(...)");
                ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                int size = f11VarA0.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = f11VarA0.get(i3);
                    i3++;
                    c11 c11Var = (c11) obj2;
                    String strH2 = c11Var.h("href");
                    xv1.e(strH2, "attr(...)");
                    String strH0 = c24.h0(strH2, "/");
                    String strD3 = c11Var.d0();
                    xv1.e(strD3, "text(...)");
                    arrayList.add(new Genre(strH0, strD3, null, 4, null));
                }
                f11 f11VarA1 = bx0Var.a0("script");
                xv1.e(f11VarA1, "select(...)");
                int size2 = f11VarA1.size();
                int i4 = 0;
                do {
                    if (i4 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = f11VarA1.get(i4);
                    i4++;
                    strR = ((c11) obj).R();
                    xv1.e(strR, "data(...)");
                } while (!c24.w(strR, "var episodes =", false));
                c11 c11Var2 = (c11) obj;
                String strR2 = c11Var2 != null ? c11Var2.R() : null;
                if (strR2 == null) {
                    strR2 = "";
                }
                String strF0 = c24.f0(strR2, "var episodes = [", strR2);
                String strI0 = c24.i0(strF0, "];", strF0);
                Pattern patternCompile = Pattern.compile("var\\s+anime_info\\s*=\\s*(\\[[^\\]]+])");
                xv1.e(patternCompile, "compile(...)");
                Matcher matcher = patternCompile.matcher(strR2);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, strR2);
                String str8 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
                if (str8 != null) {
                    qx1 qx1Var = json;
                    qx1Var.getClass();
                    list = (List) qx1Var.a(new og(w14.a), str8);
                } else {
                    list = null;
                }
                if (list == null || (str3 = (String) ic0.W(0, list)) == null) {
                    str3 = "";
                }
                if (list == null || (str4 = (String) ic0.W(2, list)) == null) {
                    str4 = "";
                }
                int i5 = 6;
                List listA0 = c24.a0(strI0, new String[]{"],["}, 0, 6);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listA0.iterator();
                while (it.hasNext()) {
                    String str9 = (String) c24.a0(k24.q(k24.q((String) it.next(), "[", "", false), "]", "", false), new String[]{","}, 0, i5).get(0);
                    if (c24.J(str9) || c24.J(str3)) {
                        episode = null;
                    } else {
                        String str10 = "ver/" + str4 + "-" + str9;
                        Integer numK = j24.k(str9);
                        episode = new Episode(str10, numK != null ? numK.intValue() : 0, "Episodio " + str9, null, "https://cdn.animeflv.net/screenshots/" + str3 + "/" + str9 + "/th_3.jpg", null, null, null, 232, null);
                    }
                    if (episode != null) {
                        arrayList2.add(episode);
                    }
                    i5 = 6;
                }
                String str11 = strH;
                List listP = v66.p(new Season(str7, 1, "Episodios", null, null, ic0.m0(arrayList2), 24, null));
                if (str11 != null) {
                    str5 = INSTANCE.getBaseUrl() + str11;
                } else {
                    str5 = null;
                }
                return new TvShow(str7, strD2, strU, null, null, null, null, dG, str5, null, null, null, listP, arrayList, null, null, null, false, 249464, null);
            } catch (Exception unused) {
                str2 = str7;
                return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
            }
        } catch (Exception unused2) {
            str2 = str6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C00481 c00481;
        String str;
        if (qj0Var instanceof C00481) {
            c00481 = (C00481) qj0Var;
            int i2 = c00481.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00481.label = i2 - Integer.MIN_VALUE;
            } else {
                c00481 = new C00481(qj0Var);
            }
        } else {
            c00481 = new C00481(qj0Var);
        }
        C00481 c00482 = c00481;
        Object tvShows$default = c00482.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00482.label;
        try {
            if (i3 == 0) {
                o56.d(tvShows$default);
                AnimeFlvService animeFlvService = service;
                xv1.e(animeFlvService, "service");
                c00482.label = 1;
                tvShows$default = AnimeFlvService.DefaultImpls.getTvShows$default(animeFlvService, null, i, c00482, 1, null);
                if (tvShows$default == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(tvShows$default);
            }
            f11 f11VarA0 = ((bx0) tvShows$default).a0("ul.ListAnimes li article");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("div.Description a.Button");
                Object objD0 = null;
                String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
                if (strH != null) {
                    c11 c11VarB1 = c11Var.b0("a div.Image figure img");
                    String strH2 = c11VarB1 != null ? c11VarB1.h("src") : null;
                    if (strH2 != null && k24.u(strH2, "http", false)) {
                        str = strH2;
                    } else if (strH2 != null) {
                        strH2 = INSTANCE.getBaseUrl() + strH2;
                        str = strH2;
                    } else {
                        str = null;
                    }
                    String strH0 = c24.h0(strH, "/");
                    c11 c11VarB2 = c11Var.b0("a h3");
                    objD0 = c11VarB2 != null ? c11VarB2.d0() : null;
                    if (objD0 == null) {
                        objD0 = "";
                    }
                    objD0 = new TvShow(strH0, objD0, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, false, 261884, null);
                }
                if (objD0 != null) {
                    arrayList.add(objD0);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C00491 c00491;
        String str2;
        Object tvShow;
        if (qj0Var instanceof C00491) {
            c00491 = (C00491) qj0Var;
            int i2 = c00491.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00491.label = i2 - Integer.MIN_VALUE;
            } else {
                c00491 = new C00491(qj0Var);
            }
        } else {
            c00491 = new C00491(qj0Var);
        }
        Object objSearch = c00491.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00491.label;
        try {
            if (i3 == 0) {
                o56.d(objSearch);
                if (c24.J(str)) {
                    return jc0.v(new Genre("accion", "Acción", null, 4, null), new Genre("artes-marciales", "Artes Marciales", null, 4, null), new Genre("aventura", "Aventuras", null, 4, null), new Genre("carreras", "Carreras", null, 4, null), new Genre("ciencia-ficcion", "Ciencia Ficción", null, 4, null), new Genre("comedia", "Comedia", null, 4, null), new Genre("demencia", "Demencia", null, 4, null), new Genre("demonios", "Demonios", null, 4, null), new Genre("deportes", "Deportes", null, 4, null), new Genre("drama", "Drama", null, 4, null), new Genre("ecchi", "Ecchi", null, 4, null), new Genre("escolares", "Escolares", null, 4, null), new Genre("espacial", "Espacial", null, 4, null), new Genre("fantasia", "Fantasía", null, 4, null), new Genre("harem", "Harem", null, 4, null), new Genre("historico", "Histórico", null, 4, null), new Genre("infantil", "Infantil", null, 4, null), new Genre("josei", "Josei", null, 4, null), new Genre("juegos", "Juegos", null, 4, null), new Genre("magia", "Magia", null, 4, null), new Genre("mecha", "Mecha", null, 4, null), new Genre("militar", "Militar", null, 4, null), new Genre("misterio", "Misterio", null, 4, null), new Genre("musica", "Música", null, 4, null), new Genre("parodia", "Parodia", null, 4, null), new Genre("policia", "Policía", null, 4, null), new Genre("psicologico", "Psicológico", null, 4, null), new Genre("recuentos-de-la-vida", "Recuentos de la vida", null, 4, null), new Genre("romance", "Romance", null, 4, null), new Genre("samurai", "Samurai", null, 4, null), new Genre("seinen", "Seinen", null, 4, null), new Genre("shoujo", "Shojo", null, 4, null), new Genre("shounen", "Shounen", null, 4, null), new Genre("sobrenatural", "Sobrenatural", null, 4, null), new Genre("superpoderes", "Superpoderes", null, 4, null), new Genre("suspenso", "Suspenso", null, 4, null), new Genre("terror", "Terror", null, 4, null), new Genre("vampiros", "Vampiros", null, 4, null), new Genre("yaoi", "Yaoi", null, 4, null), new Genre("yuri", "Yuri", null, 4, null));
                }
                if (i <= 1) {
                    AnimeFlvService animeFlvService = service;
                    c00491.label = 1;
                    objSearch = animeFlvService.search(str, i, c00491);
                    if (objSearch == tk0Var) {
                        return tk0Var;
                    }
                }
                return j21.R;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objSearch);
            f11 f11VarA0 = ((bx0) objSearch).a0("ul.ListAnimes li article");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("div.Description a.Button");
                Object obj2 = null;
                String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
                if (strH != null) {
                    String strH0 = c24.h0(strH, "/");
                    c11 c11VarB1 = c11Var.b0("a h3");
                    String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
                    if (strD0 == null) {
                        strD0 = "";
                    }
                    String str3 = strD0;
                    c11 c11VarB2 = c11Var.b0("a div.Image figure img");
                    String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                    c11 c11VarB3 = c11Var.b0("span.Type");
                    String strD1 = c11VarB3 != null ? c11VarB3.d0() : null;
                    if (strH2 == null || !k24.u(strH2, "http", false)) {
                        if (strH2 != null) {
                            obj2 = INSTANCE.getBaseUrl() + strH2;
                        }
                        str2 = obj2;
                    } else {
                        str2 = strH2;
                    }
                    if (xv1.a(strD1, "Película")) {
                        tvShow = new Movie(strH0, str3, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130812, null);
                    } else {
                        tvShow = new TvShow(strH0, str3, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261884, null);
                    }
                    obj2 = tvShow;
                }
                if (obj2 != null) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        } catch (Exception unused) {
        }
    }
}
