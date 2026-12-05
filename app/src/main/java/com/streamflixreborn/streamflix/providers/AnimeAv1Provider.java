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
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.d76;
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.lv1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mv1;
import defpackage.nc0;
import defpackage.nm3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.q46;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tl3;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.tx2;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeAv1Provider implements Provider {
    public static final AnimeAv1Provider INSTANCE;
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final nm3 retrofit;
    private static final AnimeAv1Service service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface AnimeAv1Service {

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getMovies$default(AnimeAv1Service animeAv1Service, String str, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovies");
                }
                if ((i2 & 1) != 0) {
                    str = "pelicula";
                }
                return animeAv1Service.getMovies(str, i, qj0Var);
            }

            public static /* synthetic */ Object getTvShows$default(AnimeAv1Service animeAv1Service, String str, int i, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvShows");
                }
                if ((i2 & 1) != 0) {
                    str = "score";
                }
                return animeAv1Service.getTvShows(str, i, qj0Var);
            }
        }

        @mg1("catalogo")
        Object getGenre(@me3("genre") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("catalogo")
        Object getMovies(@me3("category") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({"User-Agent: Mozilla/5.0", "Referer: https://animeav1.com/"})
        @mg1
        Object getRaw(@qv4 String str, qj0<? super tl3<wl3>> qj0Var);

        @mg1("media/{id}")
        Object getShowDetails(@tx2(TranslateLanguage.INDONESIAN) String str, qj0<? super bx0> qj0Var);

        @mg1("catalogo")
        Object getTvShows(@me3("order") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1("catalogo")
        Object search(@me3("search") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {439}, m = "getEpisodesBySeason")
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
            return AnimeAv1Provider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {446}, m = "getGenre")
    public static final class C00341 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00341(qj0<? super C00341> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {90}, m = "getHome")
    public static final class C00351 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00351(qj0<? super C00351> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getHome$2", f = "AnimeAv1Provider.kt", l = {98, 116, 139}, m = "invokeSuspend")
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

        /* JADX WARN: Code duplicated, block: B:161:0x0381  */
        /* JADX WARN: Code duplicated, block: B:164:0x0397 A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:166:0x03a5 A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:167:0x03aa  */
        /* JADX WARN: Code duplicated, block: B:169:0x03ad  */
        /* JADX WARN: Code duplicated, block: B:170:0x03b1 A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:172:0x03b7 A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:173:0x03bc  */
        /* JADX WARN: Code duplicated, block: B:175:0x03bf A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:177:0x03c9  */
        /* JADX WARN: Code duplicated, block: B:178:0x03cc  */
        /* JADX WARN: Code duplicated, block: B:180:0x03d1 A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:181:0x03e9  */
        /* JADX WARN: Code duplicated, block: B:184:0x03f7 A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:185:0x03fc  */
        /* JADX WARN: Code duplicated, block: B:187:0x03ff  */
        /* JADX WARN: Code duplicated, block: B:188:0x0402  */
        /* JADX WARN: Code duplicated, block: B:191:0x042e A[Catch: Exception -> 0x044a, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:195:0x043e A[Catch: Exception -> 0x044a, TRY_LEAVE, TryCatch #5 {Exception -> 0x044a, blocks: (B:9:0x002a, B:162:0x0382, B:164:0x0397, B:166:0x03a5, B:191:0x042e, B:170:0x03b1, B:172:0x03b7, B:175:0x03bf, B:182:0x03eb, B:184:0x03f7, B:189:0x0404, B:180:0x03d1, B:193:0x0438, B:195:0x043e), top: B:216:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:220:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:236:0x0301 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:242:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:244:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:248:0x0431 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:255:0x0304 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:261:0x0192 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:262:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:41:0x0105 A[Catch: Exception -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x00e5, blocks: (B:31:0x00e0, B:41:0x0105), top: B:242:0x00e0 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x010a  */
        /* JADX WARN: Code duplicated, block: B:45:0x010d  */
        /* JADX WARN: Code duplicated, block: B:48:0x0119  */
        /* JADX WARN: Code duplicated, block: B:50:0x0124  */
        /* JADX WARN: Code duplicated, block: B:52:0x012a A[Catch: Exception -> 0x011c, TRY_LEAVE, TryCatch #14 {Exception -> 0x011c, blocks: (B:46:0x0112, B:52:0x012a), top: B:234:0x0112 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0142  */
        /* JADX WARN: Code duplicated, block: B:59:0x0152 A[Catch: Exception -> 0x0157, TryCatch #7 {Exception -> 0x0157, blocks: (B:67:0x018f, B:57:0x014c, B:59:0x0152, B:65:0x0165), top: B:220:0x018f }] */
        /* JADX WARN: Code duplicated, block: B:61:0x015d  */
        /* JADX WARN: Code duplicated, block: B:63:0x0160  */
        /* JADX WARN: Code duplicated, block: B:64:0x0163  */
        /* JADX WARN: Code duplicated, block: B:74:0x01ba A[Catch: Exception -> 0x01c5, TRY_LEAVE, TryCatch #17 {Exception -> 0x01c5, blocks: (B:72:0x01b4, B:74:0x01ba), top: B:240:0x01b4 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x01c5  */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x01ea, code lost:
        
            if (r3 == r1) goto L160;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:180:0x03d1, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:52:0x012a, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r46) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1099
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.AnimeAv1Provider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {393, 398}, m = "getMovie")
    public static final class C00361 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00361(qj0<? super C00361> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {265}, m = "getMovies")
    public static final class C00371 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00371(qj0<? super C00371> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {479}, m = "getServers")
    public static final class C00381 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00381(qj0<? super C00381> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {285, MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE}, m = "getTvShow")
    public static final class C00391 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C00391(qj0<? super C00391> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {246}, m = "getTvShows")
    public static final class C00401 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00401(qj0<? super C00401> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.AnimeAv1Provider", f = "AnimeAv1Provider.kt", l = {218}, m = "search")
    public static final class C00411 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00411(qj0<? super C00411> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnimeAv1Provider.this.search(null, 0, this);
        }
    }

    static {
        AnimeAv1Provider animeAv1Provider = new AnimeAv1Provider();
        INSTANCE = animeAv1Provider;
        name = "AnimeAV1";
        baseUrl = "https://animeav1.com";
        language = TranslateLanguage.SPANISH;
        logo = "https://animeav1.com/favicon.png";
        ut2 okHttpClient = animeAv1Provider.getOkHttpClient();
        client = okHttpClient;
        r74 r74Var = new r74(21);
        r74Var.w(animeAv1Provider.getBaseUrl());
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(okHttpClient);
        nm3 nm3VarZ = r74Var.z();
        retrofit = nm3VarZ;
        service = (AnimeAv1Service) nm3VarZ.b(AnimeAv1Service.class);
    }

    private AnimeAv1Provider() {
    }

    private final String getEpisodePoster(String str, String str2) {
        return cd2.B("https://cdn.animeav1.com/screenshots/", str, "/", str2, ".jpg");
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

    private static final void getServers$extractFromIndex(List<Video.Server> list, rw1 rw1Var, int i, String str) {
        qw2 servers$resolveServer;
        rw1 servers$resolveList = getServers$resolveList(rw1Var, i);
        if (servers$resolveList == null) {
            return;
        }
        int size = servers$resolveList.R.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = servers$resolveList.i(i2, -1);
            if (i3 != -1 && (servers$resolveServer = getServers$resolveServer(rw1Var, i3)) != null) {
                String str2 = (String) servers$resolveServer.R;
                String str3 = (String) servers$resolveServer.S;
                if (!c24.w(str2, "Mega", true) && k24.u(str3, "http", false)) {
                    list.add(new Video.Server(str3, cd2.q(str2, " (", str, ")"), null, 4, null));
                }
            }
        }
    }

    private static final rw1 getServers$resolveList(rw1 rw1Var, int i) {
        if (i >= 0) {
            Object objH = rw1Var.h(i);
            if (objH instanceof rw1) {
                return (rw1) objH;
            }
        }
        return null;
    }

    private static final qw2 getServers$resolveServer(rw1 rw1Var, int i) {
        try {
            tw1 tw1VarF = rw1Var.f(i);
            return new qw2(rw1Var.g(tw1VarF.g("server")), rw1Var.g(tw1VarF.g("url")));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        int iIntValue;
        Object next;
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
            String strI0 = c24.i0(str, "/season/", str);
            Integer numK = j24.k(c24.f0(str, "/season/", "1"));
            iIntValue = numK != null ? numK.intValue() : 1;
            anonymousClass1.I$0 = iIntValue;
            anonymousClass1.label = 1;
            tvShow = getTvShow(strI0, anonymousClass1);
            if (tvShow == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iIntValue = anonymousClass1.I$0;
            o56.d(tvShow);
        }
        Iterator<T> it = ((TvShow) tvShow).getSeasons().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Season) next).getNumber() != iIntValue);
        Season season = (Season) next;
        return (season == null || (episodes = season.getEpisodes()) == null) ? j21.R : episodes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C00341 c00341;
        String strQ;
        Object genre;
        String str2;
        Object tvShow;
        String str3 = str;
        if (qj0Var instanceof C00341) {
            c00341 = (C00341) qj0Var;
            int i2 = c00341.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00341.label = i2 - Integer.MIN_VALUE;
            } else {
                c00341 = new C00341(qj0Var);
            }
        } else {
            c00341 = new C00341(qj0Var);
        }
        Object obj = c00341.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00341.label;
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
                AnimeAv1Service animeAv1Service = service;
                c00341.L$0 = str3;
                c00341.L$1 = strQ;
                c00341.label = 1;
                genre = animeAv1Service.getGenre(str3, i, c00341);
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
            String str4 = (String) c00341.L$1;
            String str5 = (String) c00341.L$0;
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
        f11 f11VarA0 = ((bx0) genre).a0("article");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList();
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB0 = c11Var.b0("a[href]");
            Object obj3 = null;
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH != null) {
                String strH0 = c24.h0(strH, "/");
                c11 c11VarB1 = c11Var.b0("h3");
                String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
                if (strD0 == null) {
                    strD0 = "";
                }
                String str6 = strD0;
                c11 c11VarB2 = c11Var.b0("img");
                String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                c11 c11VarB3 = c11Var.b0("div.bg-line");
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
        C00351 c00351;
        if (qj0Var instanceof C00351) {
            c00351 = (C00351) qj0Var;
            int i = c00351.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00351.label = i - Integer.MIN_VALUE;
            } else {
                c00351 = new C00351(qj0Var);
            }
        } else {
            c00351 = new C00351(qj0Var);
        }
        Object objB = c00351.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00351.label;
        try {
            if (i2 == 0) {
                o56.d(objB);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c00351.label = 1;
                objB = e86.b(anonymousClass2, c00351);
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

    /* JADX WARN: Code duplicated, block: B:29:0x009c A[Catch: Exception -> 0x0107, TryCatch #0 {Exception -> 0x0107, blocks: (B:13:0x0038, B:27:0x0094, B:29:0x009c, B:32:0x00a4, B:34:0x00b5, B:36:0x00d2, B:38:0x00da, B:39:0x00e1, B:41:0x00eb, B:42:0x00ef), top: B:57:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2 A[Catch: Exception -> 0x0107, TryCatch #0 {Exception -> 0x0107, blocks: (B:13:0x0038, B:27:0x0094, B:29:0x009c, B:32:0x00a4, B:34:0x00b5, B:36:0x00d2, B:38:0x00da, B:39:0x00e1, B:41:0x00eb, B:42:0x00ef), top: B:57:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00da A[Catch: Exception -> 0x0107, TryCatch #0 {Exception -> 0x0107, blocks: (B:13:0x0038, B:27:0x0094, B:29:0x009c, B:32:0x00a4, B:34:0x00b5, B:36:0x00d2, B:38:0x00da, B:39:0x00e1, B:41:0x00eb, B:42:0x00ef), top: B:57:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1 A[Catch: Exception -> 0x0107, TryCatch #0 {Exception -> 0x0107, blocks: (B:13:0x0038, B:27:0x0094, B:29:0x009c, B:32:0x00a4, B:34:0x00b5, B:36:0x00d2, B:38:0x00da, B:39:0x00e1, B:41:0x00eb, B:42:0x00ef), top: B:57:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb A[Catch: Exception -> 0x0107, TryCatch #0 {Exception -> 0x0107, blocks: (B:13:0x0038, B:27:0x0094, B:29:0x009c, B:32:0x00a4, B:34:0x00b5, B:36:0x00d2, B:38:0x00da, B:39:0x00e1, B:41:0x00eb, B:42:0x00ef), top: B:57:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C00361 c00361;
        AnimeAv1Provider animeAv1Provider;
        TvShow tvShow;
        String str2;
        TvShow tvShow2;
        Season season;
        List<Episode> episodes;
        Episode episode;
        wl3 wl3Var;
        String strQ;
        tw1 tw1VarJ;
        rw1 rw1VarH;
        int iR;
        Object obj;
        Integer numK;
        String id = str;
        if (qj0Var instanceof C00361) {
            c00361 = (C00361) qj0Var;
            int i = c00361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00361.label = i - Integer.MIN_VALUE;
            } else {
                c00361 = new C00361(qj0Var);
            }
        } else {
            c00361 = new C00361(qj0Var);
        }
        Object tvShow3 = c00361.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00361.label;
        int iIntValue = 1;
        try {
            if (i2 == 0) {
                o56.d(tvShow3);
                c00361.L$0 = this;
                c00361.L$1 = id;
                c00361.label = 1;
                tvShow3 = getTvShow(id, c00361);
                if (tvShow3 != tk0Var) {
                    animeAv1Provider = this;
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                id = (String) c00361.L$2;
                tvShow2 = (TvShow) c00361.L$1;
                str2 = (String) c00361.L$0;
                try {
                    o56.d(tvShow3);
                    wl3Var = (wl3) ((tl3) tvShow3).b;
                    if (wl3Var != null) {
                        strQ = wl3Var.q();
                    } else {
                        strQ = null;
                    }
                    if (strQ != null && (tw1VarJ = new tw1(strQ).h("nodes").j(2)) != null) {
                        rw1VarH = tw1VarJ.h("data");
                        tw1 tw1VarF = rw1VarH.f(1);
                        String strK = rw1VarH.k(tw1VarF.r(-1, "slug"), str2);
                        iR = tw1VarF.r(-1, "episodesCount");
                        if (iR != -1) {
                            obj = rw1VarH.get(iR);
                            if (obj instanceof Integer) {
                                iIntValue = ((Number) obj).intValue();
                            } else {
                                numK = j24.k(obj.toString());
                                if (numK != null) {
                                    iIntValue = numK.intValue();
                                }
                            }
                        }
                        id = strK + "/" + iIntValue;
                    }
                } catch (Exception unused) {
                    season = (Season) ic0.V(tvShow2.getSeasons());
                    if (season != null || (episodes = season.getEpisodes()) == null || (episode = (Episode) ic0.V(episodes)) == null || (id = episode.getId()) == null) {
                        id = str2;
                    }
                }
                String str3 = id;
                String title = tvShow2.getTitle();
                String overview = tvShow2.getOverview();
                String poster = tvShow2.getPoster();
                String poster2 = tvShow2.getPoster();
                String str4 = null;
                Integer num = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                List list = null;
                j21 j21Var = j21.R;
                return new Movie(str3, title, overview, str4, num, str5, str6, tvShow2.getRating(), poster, poster2, str7, str8, tvShow2.getGenres(), list, j21Var, j21Var, false, 76920, null);
            }
            id = (String) c00361.L$1;
            animeAv1Provider = (AnimeAv1Provider) c00361.L$0;
            o56.d(tvShow3);
            String str9 = animeAv1Provider.getBaseUrl() + "/media/" + id + "/__data.json";
            AnimeAv1Service animeAv1Service = service;
            c00361.L$0 = id;
            c00361.L$1 = tvShow;
            c00361.L$2 = id;
            c00361.label = 2;
            Object raw = animeAv1Service.getRaw(str9, c00361);
            if (raw != tk0Var) {
                tvShow2 = tvShow;
                tvShow3 = raw;
                str2 = id;
                wl3Var = (wl3) ((tl3) tvShow3).b;
                if (wl3Var != null) {
                    strQ = wl3Var.q();
                } else {
                    strQ = null;
                }
                if (strQ != null) {
                    rw1VarH = tw1VarJ.h("data");
                    tw1 tw1VarF2 = rw1VarH.f(1);
                    String strK2 = rw1VarH.k(tw1VarF2.r(-1, "slug"), str2);
                    iR = tw1VarF2.r(-1, "episodesCount");
                    if (iR != -1) {
                        obj = rw1VarH.get(iR);
                        if (obj instanceof Integer) {
                            iIntValue = ((Number) obj).intValue();
                        } else {
                            numK = j24.k(obj.toString());
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            }
                        }
                    }
                    id = strK2 + "/" + iIntValue;
                }
                String str10 = id;
                String title2 = tvShow2.getTitle();
                String overview2 = tvShow2.getOverview();
                String poster3 = tvShow2.getPoster();
                String poster4 = tvShow2.getPoster();
                String str11 = null;
                Integer num2 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                List list2 = null;
                j21 j21Var2 = j21.R;
                return new Movie(str10, title2, overview2, str11, num2, str12, str13, tvShow2.getRating(), poster3, poster4, str14, str15, tvShow2.getGenres(), list2, j21Var2, j21Var2, false, 76920, null);
            }
            return tk0Var;
        } catch (Exception unused2) {
            str2 = id;
            tvShow2 = tvShow;
            season = (Season) ic0.V(tvShow2.getSeasons());
            if (season != null) {
                id = str2;
            } else {
                id = str2;
            }
        }
        tvShow = (TvShow) tvShow3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C00371 c00371;
        String str;
        if (qj0Var instanceof C00371) {
            c00371 = (C00371) qj0Var;
            int i2 = c00371.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00371.label = i2 - Integer.MIN_VALUE;
            } else {
                c00371 = new C00371(qj0Var);
            }
        } else {
            c00371 = new C00371(qj0Var);
        }
        C00371 c00372 = c00371;
        Object movies$default = c00372.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00372.label;
        try {
            if (i3 == 0) {
                o56.d(movies$default);
                AnimeAv1Service animeAv1Service = service;
                xv1.e(animeAv1Service, "service");
                c00372.label = 1;
                movies$default = AnimeAv1Service.DefaultImpls.getMovies$default(animeAv1Service, null, i, c00372, 1, null);
                if (movies$default == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(movies$default);
            }
            f11 f11VarA0 = ((bx0) movies$default).a0("article");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("a[href]");
                Object objD0 = null;
                String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
                if (strH != null) {
                    c11 c11VarB1 = c11Var.b0("img");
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
                    c11 c11VarB2 = c11Var.b0("h3");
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

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C00381 c00381;
        Object obj;
        if (qj0Var instanceof C00381) {
            c00381 = (C00381) qj0Var;
            int i = c00381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00381.label = i - Integer.MIN_VALUE;
            } else {
                c00381 = new C00381(qj0Var);
            }
        } else {
            c00381 = new C00381(qj0Var);
        }
        Object raw = c00381.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00381.label;
        try {
            if (i2 == 0) {
                o56.d(raw);
                String str2 = (getBaseUrl() + "/media/" + str) + "/__data.json";
                AnimeAv1Service animeAv1Service = service;
                c00381.label = 1;
                raw = animeAv1Service.getRaw(str2, c00381);
                if (raw == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(raw);
            }
            wl3 wl3Var = (wl3) ((tl3) raw).b;
            if (wl3Var != null) {
                String strQ = wl3Var.q();
                ArrayList arrayList = new ArrayList();
                rw1 rw1VarH = new tw1(strQ).h("nodes");
                int i3 = 0;
                mv1 mv1VarH = q46.h(0, rw1VarH.R.size());
                ArrayList arrayList2 = new ArrayList();
                Iterator it = mv1VarH.iterator();
                while (((lv1) it).T) {
                    tw1 tw1VarJ = rw1VarH.j(((lv1) it).nextInt());
                    if (tw1VarJ != null) {
                        arrayList2.add(tw1VarJ);
                    }
                }
                int size = arrayList2.size();
                int i4 = 0;
                while (true) {
                    obj = null;
                    if (i4 >= size) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    rw1 rw1VarS = ((tw1) obj2).s("data");
                    tw1 tw1VarJ2 = rw1VarS != null ? rw1VarS.j(0) : null;
                    if (tw1VarJ2 != null) {
                        HashMap map = tw1VarJ2.a;
                        if (map.containsKey("media") && map.containsKey("episode") && map.containsKey("embeds")) {
                            obj = obj2;
                            break;
                        }
                    }
                }
                tw1 tw1Var = (tw1) obj;
                if (tw1Var == null) {
                    throw new IllegalStateException("Episode data node not found");
                }
                rw1 rw1VarH2 = tw1Var.h("data");
                tw1 tw1VarF = rw1VarH2.f(rw1VarH2.f(0).g("embeds"));
                int iR = tw1VarF.r(-1, "SUB");
                int iR2 = tw1VarF.r(-1, "DUB");
                getServers$extractFromIndex(arrayList, rw1VarH2, iR, "SUB");
                getServers$extractFromIndex(arrayList, rw1VarH2, iR2, "DUB");
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                while (i3 < size2) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    if (hashSet.add(((Video.Server) obj3).getId())) {
                        arrayList3.add(obj3);
                    }
                }
                return arrayList3;
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:119:0x031e A[Catch: Exception -> 0x0477, TRY_ENTER, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0336 A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0340 A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x034a A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x034f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0353  */
    /* JADX WARN: Code duplicated, block: B:129:0x0358 A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0360 A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0371  */
    /* JADX WARN: Code duplicated, block: B:139:0x037a A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0383  */
    /* JADX WARN: Code duplicated, block: B:143:0x03b1 A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x03c1 A[Catch: Exception -> 0x0475, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x0475, blocks: (B:117:0x0318, B:154:0x03d2, B:167:0x044d, B:149:0x03c1), top: B:189:0x0318 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x03c8 A[Catch: Exception -> 0x0477, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x03e9 A[Catch: Exception -> 0x0477, TRY_ENTER, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03f3 A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0416 A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x041d A[Catch: Exception -> 0x0477, TryCatch #2 {Exception -> 0x0477, blocks: (B:119:0x031e, B:121:0x0336, B:123:0x0340, B:125:0x034a, B:143:0x03b1, B:129:0x0358, B:131:0x0360, B:133:0x0366, B:135:0x036c, B:137:0x0372, B:139:0x037a, B:141:0x0387, B:145:0x03b9, B:146:0x03bc, B:147:0x03bd, B:157:0x03e9, B:159:0x03f3, B:161:0x0416, B:164:0x0432, B:163:0x041d, B:165:0x0449, B:166:0x044c, B:152:0x03c8, B:19:0x0096), top: B:184:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x015f A[Catch: Exception -> 0x00d5, LOOP:3: B:59:0x015d->B:60:0x015f, LOOP_END, TryCatch #4 {Exception -> 0x00d5, blocks: (B:29:0x00c5, B:31:0x00d0, B:36:0x00de, B:38:0x00e7, B:40:0x00ee, B:42:0x00f6, B:45:0x00ff, B:52:0x0129, B:54:0x0131, B:56:0x0137, B:58:0x013e, B:60:0x015f, B:61:0x019e, B:50:0x0110, B:25:0x00b0), top: B:187:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fd A[Catch: Exception -> 0x02ed, TRY_ENTER, TryCatch #1 {Exception -> 0x02ed, blocks: (B:69:0x01e6, B:76:0x01fd, B:78:0x020f), top: B:182:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x03f3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:163:0x041d, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C00391 c00391;
        String strI0;
        Object showDetails;
        AnimeAv1Provider animeAv1Provider;
        String str2;
        bx0 bx0Var;
        String str3;
        String strD0;
        String strH;
        String str4;
        c11 c11VarB0;
        Double dG;
        f11 f11VarA0;
        String str5;
        ArrayList arrayList;
        String str6;
        int size;
        int i;
        List arrayList2;
        Double d;
        String str7;
        List list;
        String str8;
        List list2;
        Double d2;
        Object raw;
        AnimeAv1Provider animeAv1Provider2;
        String strD1;
        List list3;
        Double d3;
        String str9;
        ArrayList arrayListM;
        ArrayList arrayList3;
        int size2;
        int i2;
        int i3;
        String str10;
        Object obj;
        int i4;
        int i5;
        int size3;
        String strValueOf;
        f11 f11VarA1;
        ArrayList arrayList4;
        int size4;
        int i6;
        int i7;
        Object obj2;
        int i8;
        c11 c11Var;
        c11 c11VarB1;
        String strH2;
        c11 c11VarB2;
        int iIntValue;
        c11 c11VarB3;
        String str11;
        String strH3;
        Episode episode;
        String strD2;
        Integer numK;
        List list4;
        wl3 wl3Var;
        String strQ;
        String str12;
        Double d4;
        tw1 tw1VarJ;
        rw1 rw1VarE;
        int iIntValue2;
        String str13 = str;
        if (qj0Var instanceof C00391) {
            c00391 = (C00391) qj0Var;
            int i9 = c00391.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c00391.label = i9 - Integer.MIN_VALUE;
            } else {
                c00391 = new C00391(qj0Var);
            }
        } else {
            c00391 = new C00391(qj0Var);
        }
        Object obj3 = c00391.result;
        tk0 tk0Var = tk0.R;
        int i10 = c00391.label;
        try {
            try {
                if (i10 == 0) {
                    o56.d(obj3);
                    strI0 = c24.w(str13, "/", false) ? c24.i0(str13, "/", str13) : str13;
                    try {
                        AnimeAv1Service animeAv1Service = service;
                        c00391.L$0 = this;
                        c00391.L$1 = str13;
                        c00391.L$2 = strI0;
                        c00391.label = 1;
                        showDetails = animeAv1Service.getShowDetails(strI0, c00391);
                        if (showDetails == tk0Var) {
                            return tk0Var;
                        }
                        animeAv1Provider = this;
                    } catch (Exception unused) {
                        str2 = strI0;
                        return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
                    }
                } else if (i10 == 1) {
                    str2 = (String) c00391.L$2;
                    String str14 = (String) c00391.L$1;
                    animeAv1Provider = (AnimeAv1Provider) c00391.L$0;
                    try {
                        o56.d(obj3);
                        strI0 = str2;
                        str13 = str14;
                        showDetails = obj3;
                    } catch (Exception unused2) {
                        return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    List list5 = (List) c00391.L$9;
                    List list6 = (List) c00391.L$8;
                    d2 = (Double) c00391.L$7;
                    strH = (String) c00391.L$6;
                    str8 = (String) c00391.L$5;
                    str3 = (String) c00391.L$4;
                    bx0Var = (bx0) c00391.L$3;
                    String str15 = (String) c00391.L$2;
                    str13 = (String) c00391.L$1;
                    animeAv1Provider2 = (AnimeAv1Provider) c00391.L$0;
                    try {
                        o56.d(obj3);
                        raw = obj3;
                        str6 = "Episodio ";
                        str5 = "select(...)";
                        strI0 = str15;
                        list4 = list6;
                        str4 = "src";
                        arrayList2 = list5;
                        try {
                            wl3Var = (wl3) ((tl3) raw).b;
                            if (wl3Var != null) {
                                try {
                                    strQ = wl3Var.q();
                                } catch (Exception unused3) {
                                    list = arrayList2;
                                    list2 = list4;
                                    str7 = str6;
                                    list3 = list2;
                                    d3 = d2;
                                    arrayList2 = list;
                                    str2 = strI0;
                                    String str16 = str8;
                                    str9 = strH;
                                    String str17 = str3;
                                    if (arrayList2.isEmpty()) {
                                        f11VarA1 = bx0Var.a0("section:has(h2:contains(Episodios)) article");
                                        xv1.e(f11VarA1, str5);
                                        arrayList4 = new ArrayList();
                                        size4 = f11VarA1.size();
                                        i6 = 0;
                                        i7 = 0;
                                        while (i7 < size4) {
                                            obj2 = f11VarA1.get(i7);
                                            i7++;
                                            i8 = i6 + 1;
                                            if (i6 < 0) {
                                                jc0.A();
                                                throw null;
                                            }
                                            c11Var = (c11) obj2;
                                            c11VarB1 = c11Var.b0("a[href*=/media/]");
                                            if (c11VarB1 != null) {
                                                strH2 = c11VarB1.h("href");
                                            } else {
                                                strH2 = null;
                                            }
                                            if (strH2 == null) {
                                                episode = null;
                                                str11 = str4;
                                            } else {
                                                c11VarB2 = c11Var.b0("div.bg-line span");
                                                if (c11VarB2 != null) {
                                                    iIntValue = i8;
                                                } else {
                                                    iIntValue = i8;
                                                }
                                                c11VarB3 = c11Var.b0("img");
                                                if (c11VarB3 != null) {
                                                    str11 = str4;
                                                    strH3 = c11VarB3.h(str11);
                                                } else {
                                                    str11 = str4;
                                                    strH3 = null;
                                                }
                                                episode = new Episode(c24.f0(strH2, "/media/", strH2), iIntValue, str7 + iIntValue, null, strH3, null, null, null, 232, null);
                                            }
                                            if (episode != null) {
                                                arrayList4.add(episode);
                                            }
                                            i6 = i8;
                                            str4 = str11;
                                        }
                                        arrayList2.addAll(arrayList4);
                                    } else if (arrayList2.size() > 1) {
                                        nc0.E(arrayList2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$$inlined$sortBy$1
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                            }
                                        });
                                    }
                                    arrayListM = ic0.M(arrayList2, 50);
                                    arrayList3 = new ArrayList(kc0.B(arrayListM, 10));
                                    size2 = arrayListM.size();
                                    i2 = 0;
                                    i3 = 0;
                                    while (i2 < size2) {
                                        obj = arrayListM.get(i2);
                                        i2++;
                                        i4 = i3 + 1;
                                        if (i3 < 0) {
                                            jc0.A();
                                            throw null;
                                        }
                                        List list7 = (List) obj;
                                        int i11 = i3 * 50;
                                        i5 = i11 + 1;
                                        size3 = i11 + list7.size();
                                        String str18 = str2 + "/season/" + i4;
                                        if (i5 == size3) {
                                            strValueOf = String.valueOf(i5);
                                        } else {
                                            strValueOf = i5 + " - " + size3;
                                        }
                                        arrayList3.add(new Season(str18, i4, strValueOf, str9, null, list7, 16, null));
                                        i3 = i4;
                                    }
                                    str10 = str2;
                                    return new TvShow(str10, str17, str16, null, null, null, null, d3, str9, str9, null, null, arrayList3, list3, null, null, null, false, 248952, null);
                                }
                            } else {
                                strQ = null;
                            }
                            if (strQ != null || (tw1VarJ = new tw1(strQ).h("nodes").j(2)) == null) {
                                str12 = strI0;
                                d4 = d2;
                            } else {
                                rw1 rw1VarH = tw1VarJ.h("data");
                                tw1 tw1VarF = rw1VarH.f(1);
                                String string = rw1VarH.get(tw1VarF.g(TranslateLanguage.INDONESIAN)).toString();
                                str12 = strI0;
                                d4 = d2;
                                try {
                                    String strK = rw1VarH.k(tw1VarF.r(-1, "slug"), str13);
                                    int iR = tw1VarF.r(-1, "episodes");
                                    if (iR != -1) {
                                        try {
                                            rw1VarE = rw1VarH.e(iR);
                                        } catch (Exception unused4) {
                                            strI0 = str12;
                                            d2 = d4;
                                            list = arrayList2;
                                            list2 = list4;
                                            str7 = str6;
                                            list3 = list2;
                                            d3 = d2;
                                            arrayList2 = list;
                                            str2 = strI0;
                                        }
                                    } else {
                                        rw1VarE = null;
                                    }
                                    if (rw1VarE != null) {
                                        int size5 = rw1VarE.R.size();
                                        int i12 = 0;
                                        while (i12 < size5) {
                                            int i13 = size5;
                                            rw1 rw1Var = rw1VarE;
                                            try {
                                                Object obj4 = rw1VarH.get(rw1VarH.f(rw1VarE.getInt(i12)).g("number"));
                                                if (obj4 instanceof Integer) {
                                                    iIntValue2 = ((Number) obj4).intValue();
                                                } else {
                                                    Integer numK2 = j24.k(obj4.toString());
                                                    iIntValue2 = numK2 != null ? numK2.intValue() : i12 + 1;
                                                }
                                            } catch (Exception unused5) {
                                            }
                                            String str19 = strK + "/" + iIntValue2;
                                            StringBuilder sb = new StringBuilder();
                                            rw1 rw1Var2 = rw1VarH;
                                            str7 = str6;
                                            try {
                                                sb.append(str7);
                                                sb.append(iIntValue2);
                                                arrayList2.add(new Episode(str19, iIntValue2, sb.toString(), null, animeAv1Provider2.getEpisodePoster(string, String.valueOf(iIntValue2)), null, null, null, 232, null));
                                                i12++;
                                                str6 = str7;
                                                size5 = i13;
                                                rw1VarE = rw1Var;
                                                rw1VarH = rw1Var2;
                                            } catch (Exception unused6) {
                                                strI0 = str12;
                                                d2 = d4;
                                                list = arrayList2;
                                                list2 = list4;
                                                list3 = list2;
                                                d3 = d2;
                                                arrayList2 = list;
                                                str2 = strI0;
                                                String str110 = str8;
                                                str9 = strH;
                                                String str111 = str3;
                                                if (arrayList2.isEmpty()) {
                                                    f11VarA1 = bx0Var.a0("section:has(h2:contains(Episodios)) article");
                                                    xv1.e(f11VarA1, str5);
                                                    arrayList4 = new ArrayList();
                                                    size4 = f11VarA1.size();
                                                    i6 = 0;
                                                    i7 = 0;
                                                    while (i7 < size4) {
                                                        obj2 = f11VarA1.get(i7);
                                                        i7++;
                                                        i8 = i6 + 1;
                                                        if (i6 < 0) {
                                                            jc0.A();
                                                            throw null;
                                                        }
                                                        c11Var = (c11) obj2;
                                                        c11VarB1 = c11Var.b0("a[href*=/media/]");
                                                        if (c11VarB1 != null) {
                                                            strH2 = c11VarB1.h("href");
                                                        } else {
                                                            strH2 = null;
                                                        }
                                                        if (strH2 == null) {
                                                            episode = null;
                                                            str11 = str4;
                                                        } else {
                                                            c11VarB2 = c11Var.b0("div.bg-line span");
                                                            if (c11VarB2 != null) {
                                                                iIntValue = i8;
                                                            } else {
                                                                iIntValue = i8;
                                                            }
                                                            c11VarB3 = c11Var.b0("img");
                                                            if (c11VarB3 != null) {
                                                                str11 = str4;
                                                                strH3 = c11VarB3.h(str11);
                                                            } else {
                                                                str11 = str4;
                                                                strH3 = null;
                                                            }
                                                            episode = new Episode(c24.f0(strH2, "/media/", strH2), iIntValue, str7 + iIntValue, null, strH3, null, null, null, 232, null);
                                                        }
                                                        if (episode != null) {
                                                            arrayList4.add(episode);
                                                        }
                                                        i6 = i8;
                                                        str4 = str11;
                                                    }
                                                    arrayList2.addAll(arrayList4);
                                                } else if (arrayList2.size() > 1) {
                                                    nc0.E(arrayList2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$$inlined$sortBy$1
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // java.util.Comparator
                                                        public final int compare(T t, T t2) {
                                                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                                        }
                                                    });
                                                }
                                                arrayListM = ic0.M(arrayList2, 50);
                                                arrayList3 = new ArrayList(kc0.B(arrayListM, 10));
                                                size2 = arrayListM.size();
                                                i2 = 0;
                                                i3 = 0;
                                                while (i2 < size2) {
                                                    obj = arrayListM.get(i2);
                                                    i2++;
                                                    i4 = i3 + 1;
                                                    if (i3 < 0) {
                                                        jc0.A();
                                                        throw null;
                                                    }
                                                    List list8 = (List) obj;
                                                    int i14 = i3 * 50;
                                                    i5 = i14 + 1;
                                                    size3 = i14 + list8.size();
                                                    String str112 = str2 + "/season/" + i4;
                                                    if (i5 == size3) {
                                                        strValueOf = String.valueOf(i5);
                                                    } else {
                                                        strValueOf = i5 + " - " + size3;
                                                    }
                                                    arrayList3.add(new Season(str112, i4, strValueOf, str9, null, list8, 16, null));
                                                    i3 = i4;
                                                }
                                                str10 = str2;
                                                return new TvShow(str10, str111, str110, null, null, null, null, d3, str9, str9, null, null, arrayList3, list3, null, null, null, false, 248952, null);
                                            }
                                        }
                                    }
                                } catch (Exception unused7) {
                                    str7 = str6;
                                }
                            }
                            str7 = str6;
                            str2 = str12;
                            d3 = d4;
                            list3 = list4;
                        } catch (Exception unused8) {
                            str7 = str6;
                        }
                    } catch (Exception unused9) {
                        list = list5;
                        str7 = "Episodio ";
                        str5 = "select(...)";
                        strI0 = str15;
                        str4 = "src";
                        list2 = list6;
                        list3 = list2;
                        d3 = d2;
                        arrayList2 = list;
                        str2 = strI0;
                        String str113 = str8;
                        str9 = strH;
                        String str114 = str3;
                        if (arrayList2.isEmpty()) {
                            f11VarA1 = bx0Var.a0("section:has(h2:contains(Episodios)) article");
                            xv1.e(f11VarA1, str5);
                            arrayList4 = new ArrayList();
                            size4 = f11VarA1.size();
                            i6 = 0;
                            i7 = 0;
                            while (i7 < size4) {
                                obj2 = f11VarA1.get(i7);
                                i7++;
                                i8 = i6 + 1;
                                if (i6 < 0) {
                                    jc0.A();
                                    throw null;
                                }
                                c11Var = (c11) obj2;
                                c11VarB1 = c11Var.b0("a[href*=/media/]");
                                if (c11VarB1 != null) {
                                    strH2 = c11VarB1.h("href");
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 == null) {
                                    episode = null;
                                    str11 = str4;
                                } else {
                                    c11VarB2 = c11Var.b0("div.bg-line span");
                                    if (c11VarB2 != null) {
                                        iIntValue = i8;
                                    } else {
                                        iIntValue = i8;
                                    }
                                    c11VarB3 = c11Var.b0("img");
                                    if (c11VarB3 != null) {
                                        str11 = str4;
                                        strH3 = c11VarB3.h(str11);
                                    } else {
                                        str11 = str4;
                                        strH3 = null;
                                    }
                                    episode = new Episode(c24.f0(strH2, "/media/", strH2), iIntValue, str7 + iIntValue, null, strH3, null, null, null, 232, null);
                                }
                                if (episode != null) {
                                    arrayList4.add(episode);
                                }
                                i6 = i8;
                                str4 = str11;
                            }
                            arrayList2.addAll(arrayList4);
                        } else if (arrayList2.size() > 1) {
                            nc0.E(arrayList2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                }
                            });
                        }
                        arrayListM = ic0.M(arrayList2, 50);
                        arrayList3 = new ArrayList(kc0.B(arrayListM, 10));
                        size2 = arrayListM.size();
                        i2 = 0;
                        i3 = 0;
                        while (i2 < size2) {
                            obj = arrayListM.get(i2);
                            i2++;
                            i4 = i3 + 1;
                            if (i3 < 0) {
                                jc0.A();
                                throw null;
                            }
                            List list9 = (List) obj;
                            int i15 = i3 * 50;
                            i5 = i15 + 1;
                            size3 = i15 + list9.size();
                            String str115 = str2 + "/season/" + i4;
                            if (i5 == size3) {
                                strValueOf = String.valueOf(i5);
                            } else {
                                strValueOf = i5 + " - " + size3;
                            }
                            arrayList3.add(new Season(str115, i4, strValueOf, str9, null, list9, 16, null));
                            i3 = i4;
                        }
                        str10 = str2;
                        return new TvShow(str10, str114, str113, null, null, null, null, d3, str9, str9, null, null, arrayList3, list3, null, null, null, false, 248952, null);
                    }
                    String str116 = str8;
                    str9 = strH;
                    String str117 = str3;
                    try {
                        if (arrayList2.isEmpty()) {
                            f11VarA1 = bx0Var.a0("section:has(h2:contains(Episodios)) article");
                            xv1.e(f11VarA1, str5);
                            arrayList4 = new ArrayList();
                            size4 = f11VarA1.size();
                            i6 = 0;
                            i7 = 0;
                            while (i7 < size4) {
                                obj2 = f11VarA1.get(i7);
                                i7++;
                                i8 = i6 + 1;
                                if (i6 < 0) {
                                    jc0.A();
                                    throw null;
                                }
                                c11Var = (c11) obj2;
                                c11VarB1 = c11Var.b0("a[href*=/media/]");
                                if (c11VarB1 != null) {
                                    strH2 = c11VarB1.h("href");
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 == null) {
                                    episode = null;
                                    str11 = str4;
                                } else {
                                    c11VarB2 = c11Var.b0("div.bg-line span");
                                    if (c11VarB2 != null || (strD2 = c11VarB2.d0()) == null || (numK = j24.k(strD2)) == null) {
                                        iIntValue = i8;
                                    } else {
                                        iIntValue = numK.intValue();
                                    }
                                    c11VarB3 = c11Var.b0("img");
                                    if (c11VarB3 != null) {
                                        str11 = str4;
                                        strH3 = c11VarB3.h(str11);
                                    } else {
                                        str11 = str4;
                                        strH3 = null;
                                    }
                                    episode = new Episode(c24.f0(strH2, "/media/", strH2), iIntValue, str7 + iIntValue, null, strH3, null, null, null, 232, null);
                                }
                                if (episode != null) {
                                    arrayList4.add(episode);
                                }
                                i6 = i8;
                                str4 = str11;
                            }
                            arrayList2.addAll(arrayList4);
                        } else if (arrayList2.size() > 1) {
                            nc0.E(arrayList2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                                }
                            });
                        }
                        arrayListM = ic0.M(arrayList2, 50);
                        arrayList3 = new ArrayList(kc0.B(arrayListM, 10));
                        size2 = arrayListM.size();
                        i2 = 0;
                        i3 = 0;
                        while (i2 < size2) {
                            obj = arrayListM.get(i2);
                            i2++;
                            i4 = i3 + 1;
                            if (i3 < 0) {
                                jc0.A();
                                throw null;
                            }
                            List list10 = (List) obj;
                            int i16 = i3 * 50;
                            i5 = i16 + 1;
                            size3 = i16 + list10.size();
                            String str118 = str2 + "/season/" + i4;
                            if (i5 == size3) {
                                strValueOf = String.valueOf(i5);
                            } else {
                                strValueOf = i5 + " - " + size3;
                            }
                            arrayList3.add(new Season(str118, i4, strValueOf, str9, null, list10, 16, null));
                            i3 = i4;
                        }
                        str10 = str2;
                        try {
                            return new TvShow(str10, str117, str116, null, null, null, null, d3, str9, str9, null, null, arrayList3, list3, null, null, null, false, 248952, null);
                        } catch (Exception unused10) {
                            str2 = str10;
                            return new TvShow(str2, "Error al cargar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 262140, null);
                        }
                    } catch (Exception unused11) {
                    }
                }
                if (strH != null) {
                    str4 = "src";
                    if (k24.u(strH, "http", false)) {
                    }
                    c11VarB0 = bx0Var.b0("div.text-2xl.font-bold");
                    if (c11VarB0 != null || (strD1 = c11VarB0.d0()) == null) {
                        dG = null;
                    } else {
                        dG = i24.g(strD1);
                    }
                    f11VarA0 = bx0Var.a0("a[href*=/catalogo?genre=]");
                    xv1.e(f11VarA0, "select(...)");
                    str5 = "select(...)";
                    str6 = "Episodio ";
                    arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                    size = f11VarA0.size();
                    i = 0;
                    while (i < size) {
                        Object obj5 = f11VarA0.get(i);
                        int i17 = i + 1;
                        int i18 = size;
                        c11 c11Var2 = (c11) obj5;
                        String strH4 = c11Var2.h("href");
                        xv1.e(strH4, "attr(...)");
                        String strH0 = c24.h0(strH4, "/");
                        String strD3 = c11Var2.d0();
                        xv1.e(strD3, "text(...)");
                        arrayList.add(new Genre(strH0, strD3, null, 4, null));
                        size = i18;
                        i = i17;
                    }
                    arrayList2 = new ArrayList();
                    String str20 = animeAv1Provider.getBaseUrl() + "/media/" + strI0 + "/__data.json";
                    AnimeAv1Service animeAv1Service2 = service;
                    c00391.L$0 = animeAv1Provider;
                    c00391.L$1 = str13;
                    c00391.L$2 = strI0;
                    c00391.L$3 = bx0Var;
                    c00391.L$4 = str3;
                    c00391.L$5 = strD0;
                    c00391.L$6 = strH;
                    c00391.L$7 = dG;
                    c00391.L$8 = arrayList;
                    c00391.L$9 = arrayList2;
                    d = dG;
                    c00391.label = 2;
                    raw = animeAv1Service2.getRaw(str20, c00391);
                    if (raw == tk0Var) {
                        return tk0Var;
                    }
                    animeAv1Provider2 = animeAv1Provider;
                    str8 = strD0;
                    d2 = d;
                    list4 = arrayList;
                    wl3Var = (wl3) ((tl3) raw).b;
                    if (wl3Var != null) {
                        strQ = wl3Var.q();
                    } else {
                        strQ = null;
                    }
                    if (strQ != null) {
                        str12 = strI0;
                        d4 = d2;
                    } else {
                        str12 = strI0;
                        d4 = d2;
                    }
                    str7 = str6;
                    str2 = str12;
                    d3 = d4;
                    list3 = list4;
                    String str119 = str8;
                    str9 = strH;
                    String str1110 = str3;
                    if (arrayList2.isEmpty()) {
                        f11VarA1 = bx0Var.a0("section:has(h2:contains(Episodios)) article");
                        xv1.e(f11VarA1, str5);
                        arrayList4 = new ArrayList();
                        size4 = f11VarA1.size();
                        i6 = 0;
                        i7 = 0;
                        while (i7 < size4) {
                            obj2 = f11VarA1.get(i7);
                            i7++;
                            i8 = i6 + 1;
                            if (i6 < 0) {
                                jc0.A();
                                throw null;
                            }
                            c11Var = (c11) obj2;
                            c11VarB1 = c11Var.b0("a[href*=/media/]");
                            if (c11VarB1 != null) {
                                strH2 = c11VarB1.h("href");
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                episode = null;
                                str11 = str4;
                            } else {
                                c11VarB2 = c11Var.b0("div.bg-line span");
                                if (c11VarB2 != null) {
                                    iIntValue = i8;
                                } else {
                                    iIntValue = i8;
                                }
                                c11VarB3 = c11Var.b0("img");
                                if (c11VarB3 != null) {
                                    str11 = str4;
                                    strH3 = c11VarB3.h(str11);
                                } else {
                                    str11 = str4;
                                    strH3 = null;
                                }
                                episode = new Episode(c24.f0(strH2, "/media/", strH2), iIntValue, str7 + iIntValue, null, strH3, null, null, null, 232, null);
                            }
                            if (episode != null) {
                                arrayList4.add(episode);
                            }
                            i6 = i8;
                            str4 = str11;
                        }
                        arrayList2.addAll(arrayList4);
                    } else if (arrayList2.size() > 1) {
                        nc0.E(arrayList2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                            }
                        });
                    }
                    arrayListM = ic0.M(arrayList2, 50);
                    arrayList3 = new ArrayList(kc0.B(arrayListM, 10));
                    size2 = arrayListM.size();
                    i2 = 0;
                    i3 = 0;
                    while (i2 < size2) {
                        obj = arrayListM.get(i2);
                        i2++;
                        i4 = i3 + 1;
                        if (i3 < 0) {
                            jc0.A();
                            throw null;
                        }
                        List list11 = (List) obj;
                        int i19 = i3 * 50;
                        i5 = i19 + 1;
                        size3 = i19 + list11.size();
                        String str1111 = str2 + "/season/" + i4;
                        if (i5 == size3) {
                            strValueOf = String.valueOf(i5);
                        } else {
                            strValueOf = i5 + " - " + size3;
                        }
                        arrayList3.add(new Season(str1111, i4, strValueOf, str9, null, list11, 16, null));
                        i3 = i4;
                    }
                    str10 = str2;
                    return new TvShow(str10, str1110, str119, null, null, null, null, d3, str9, str9, null, null, arrayList3, list3, null, null, null, false, 248952, null);
                }
                str4 = "src";
                c00391.label = 2;
                raw = animeAv1Service2.getRaw(str20, c00391);
                if (raw == tk0Var) {
                    return tk0Var;
                }
                animeAv1Provider2 = animeAv1Provider;
                str8 = strD0;
                d2 = d;
                list4 = arrayList;
                wl3Var = (wl3) ((tl3) raw).b;
                if (wl3Var != null) {
                    strQ = wl3Var.q();
                } else {
                    strQ = null;
                }
                if (strQ != null) {
                    str12 = strI0;
                    d4 = d2;
                } else {
                    str12 = strI0;
                    d4 = d2;
                }
                str7 = str6;
                str2 = str12;
                d3 = d4;
                list3 = list4;
                String str1112 = str8;
                str9 = strH;
                String str1113 = str3;
                if (arrayList2.isEmpty()) {
                    f11VarA1 = bx0Var.a0("section:has(h2:contains(Episodios)) article");
                    xv1.e(f11VarA1, str5);
                    arrayList4 = new ArrayList();
                    size4 = f11VarA1.size();
                    i6 = 0;
                    i7 = 0;
                    while (i7 < size4) {
                        obj2 = f11VarA1.get(i7);
                        i7++;
                        i8 = i6 + 1;
                        if (i6 < 0) {
                            jc0.A();
                            throw null;
                        }
                        c11Var = (c11) obj2;
                        c11VarB1 = c11Var.b0("a[href*=/media/]");
                        if (c11VarB1 != null) {
                            strH2 = c11VarB1.h("href");
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            episode = null;
                            str11 = str4;
                        } else {
                            c11VarB2 = c11Var.b0("div.bg-line span");
                            if (c11VarB2 != null) {
                                iIntValue = i8;
                            } else {
                                iIntValue = i8;
                            }
                            c11VarB3 = c11Var.b0("img");
                            if (c11VarB3 != null) {
                                str11 = str4;
                                strH3 = c11VarB3.h(str11);
                            } else {
                                str11 = str4;
                                strH3 = null;
                            }
                            episode = new Episode(c24.f0(strH2, "/media/", strH2), iIntValue, str7 + iIntValue, null, strH3, null, null, null, 232, null);
                        }
                        if (episode != null) {
                            arrayList4.add(episode);
                        }
                        i6 = i8;
                        str4 = str11;
                    }
                    arrayList2.addAll(arrayList4);
                } else if (arrayList2.size() > 1) {
                    nc0.E(arrayList2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                        }
                    });
                }
                arrayListM = ic0.M(arrayList2, 50);
                arrayList3 = new ArrayList(kc0.B(arrayListM, 10));
                size2 = arrayListM.size();
                i2 = 0;
                i3 = 0;
                while (i2 < size2) {
                    obj = arrayListM.get(i2);
                    i2++;
                    i4 = i3 + 1;
                    if (i3 < 0) {
                        jc0.A();
                        throw null;
                    }
                    List list12 = (List) obj;
                    int i110 = i3 * 50;
                    i5 = i110 + 1;
                    size3 = i110 + list12.size();
                    String str1114 = str2 + "/season/" + i4;
                    if (i5 == size3) {
                        strValueOf = String.valueOf(i5);
                    } else {
                        strValueOf = i5 + " - " + size3;
                    }
                    arrayList3.add(new Season(str1114, i4, strValueOf, str9, null, list12, 16, null));
                    i3 = i4;
                }
                str10 = str2;
                return new TvShow(str10, str1113, str1112, null, null, null, null, d3, str9, str9, null, null, arrayList3, list3, null, null, null, false, 248952, null);
            } catch (Exception unused12) {
                str7 = str6;
                list = arrayList2;
                str8 = strD0;
                list2 = arrayList;
                d2 = d;
                list3 = list2;
                d3 = d2;
                arrayList2 = list;
                str2 = strI0;
                String str1115 = str8;
                str9 = strH;
                String str1116 = str3;
                if (arrayList2.isEmpty()) {
                    f11VarA1 = bx0Var.a0("section:has(h2:contains(Episodios)) article");
                    xv1.e(f11VarA1, str5);
                    arrayList4 = new ArrayList();
                    size4 = f11VarA1.size();
                    i6 = 0;
                    i7 = 0;
                    while (i7 < size4) {
                        obj2 = f11VarA1.get(i7);
                        i7++;
                        i8 = i6 + 1;
                        if (i6 < 0) {
                            jc0.A();
                            throw null;
                        }
                        c11Var = (c11) obj2;
                        c11VarB1 = c11Var.b0("a[href*=/media/]");
                        if (c11VarB1 != null) {
                            strH2 = c11VarB1.h("href");
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            episode = null;
                            str11 = str4;
                        } else {
                            c11VarB2 = c11Var.b0("div.bg-line span");
                            if (c11VarB2 != null) {
                                iIntValue = i8;
                            } else {
                                iIntValue = i8;
                            }
                            c11VarB3 = c11Var.b0("img");
                            if (c11VarB3 != null) {
                                str11 = str4;
                                strH3 = c11VarB3.h(str11);
                            } else {
                                str11 = str4;
                                strH3 = null;
                            }
                            episode = new Episode(c24.f0(strH2, "/media/", strH2), iIntValue, str7 + iIntValue, null, strH3, null, null, null, 232, null);
                        }
                        if (episode != null) {
                            arrayList4.add(episode);
                        }
                        i6 = i8;
                        str4 = str11;
                    }
                    arrayList2.addAll(arrayList4);
                } else if (arrayList2.size() > 1) {
                    nc0.E(arrayList2, new Comparator() { // from class: com.streamflixreborn.streamflix.providers.AnimeAv1Provider$getTvShow$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                        }
                    });
                }
                arrayListM = ic0.M(arrayList2, 50);
                arrayList3 = new ArrayList(kc0.B(arrayListM, 10));
                size2 = arrayListM.size();
                i2 = 0;
                i3 = 0;
                while (i2 < size2) {
                    obj = arrayListM.get(i2);
                    i2++;
                    i4 = i3 + 1;
                    if (i3 < 0) {
                        jc0.A();
                        throw null;
                    }
                    List list13 = (List) obj;
                    int i111 = i3 * 50;
                    i5 = i111 + 1;
                    size3 = i111 + list13.size();
                    String str1117 = str2 + "/season/" + i4;
                    if (i5 == size3) {
                        strValueOf = String.valueOf(i5);
                    } else {
                        strValueOf = i5 + " - " + size3;
                    }
                    arrayList3.add(new Season(str1117, i4, strValueOf, str9, null, list13, 16, null));
                    i3 = i4;
                }
                str10 = str2;
                return new TvShow(str10, str1116, str1115, null, null, null, null, d3, str9, str9, null, null, arrayList3, list3, null, null, null, false, 248952, null);
            }
            String str21 = animeAv1Provider.getBaseUrl() + "/media/" + strI0 + "/__data.json";
            AnimeAv1Service animeAv1Service3 = service;
            c00391.L$0 = animeAv1Provider;
            c00391.L$1 = str13;
            c00391.L$2 = strI0;
            c00391.L$3 = bx0Var;
            c00391.L$4 = str3;
            c00391.L$5 = strD0;
            c00391.L$6 = strH;
            c00391.L$7 = dG;
            c00391.L$8 = arrayList;
            c00391.L$9 = arrayList2;
            d = dG;
        } catch (Exception unused13) {
            d = dG;
        }
        bx0Var = (bx0) showDetails;
        c11 c11VarB4 = bx0Var.b0("h1");
        String strD4 = c11VarB4 != null ? c11VarB4.d0() : null;
        if (strD4 == null) {
            strD4 = "";
        }
        str3 = strD4;
        c11 c11VarB5 = bx0Var.b0("div.entry p");
        strD0 = c11VarB5 != null ? c11VarB5.d0() : null;
        c11 c11VarB6 = bx0Var.b0("img[src*=/covers/]");
        strH = c11VarB6 != null ? c11VarB6.h("src") : null;
        if (strH != null) {
            strH = INSTANCE.getBaseUrl() + strH;
        } else {
            strH = null;
        }
        c11VarB0 = bx0Var.b0("div.text-2xl.font-bold");
        if (c11VarB0 != null) {
            dG = null;
        } else {
            dG = null;
        }
        f11VarA0 = bx0Var.a0("a[href*=/catalogo?genre=]");
        xv1.e(f11VarA0, "select(...)");
        str5 = "select(...)";
        str6 = "Episodio ";
        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        size = f11VarA0.size();
        i = 0;
        while (i < size) {
            Object obj6 = f11VarA0.get(i);
            int i112 = i + 1;
            int i113 = size;
            c11 c11Var3 = (c11) obj6;
            String strH5 = c11Var3.h("href");
            xv1.e(strH5, "attr(...)");
            String strH1 = c24.h0(strH5, "/");
            String strD5 = c11Var3.d0();
            xv1.e(strD5, "text(...)");
            arrayList.add(new Genre(strH1, strD5, null, 4, null));
            size = i113;
            i = i112;
        }
        arrayList2 = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C00401 c00401;
        String str;
        if (qj0Var instanceof C00401) {
            c00401 = (C00401) qj0Var;
            int i2 = c00401.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00401.label = i2 - Integer.MIN_VALUE;
            } else {
                c00401 = new C00401(qj0Var);
            }
        } else {
            c00401 = new C00401(qj0Var);
        }
        C00401 c00402 = c00401;
        Object tvShows$default = c00402.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00402.label;
        try {
            if (i3 == 0) {
                o56.d(tvShows$default);
                AnimeAv1Service animeAv1Service = service;
                xv1.e(animeAv1Service, "service");
                c00402.label = 1;
                tvShows$default = AnimeAv1Service.DefaultImpls.getTvShows$default(animeAv1Service, null, i, c00402, 1, null);
                if (tvShows$default == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(tvShows$default);
            }
            f11 f11VarA0 = ((bx0) tvShows$default).a0("article");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("a[href]");
                Object objD0 = null;
                String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
                if (strH != null) {
                    c11 c11VarB1 = c11Var.b0("img");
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
                    c11 c11VarB2 = c11Var.b0("h3");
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
        C00411 c00411;
        String str2;
        String strD0;
        if (qj0Var instanceof C00411) {
            c00411 = (C00411) qj0Var;
            int i2 = c00411.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00411.label = i2 - Integer.MIN_VALUE;
            } else {
                c00411 = new C00411(qj0Var);
            }
        } else {
            c00411 = new C00411(qj0Var);
        }
        Object objSearch = c00411.result;
        tk0 tk0Var = tk0.R;
        int i3 = c00411.label;
        try {
            if (i3 == 0) {
                o56.d(objSearch);
                if (c24.J(str)) {
                    return jc0.v(new Genre("accion", "Acción", null, 4, null), new Genre("antropomorfico", "Antropomórfico", null, 4, null), new Genre("artes-marciales", "Artes Marciales", null, 4, null), new Genre("aventuras", "Aventuras", null, 4, null), new Genre("carreras", "Carreras", null, 4, null), new Genre("ciencia-ficcion", "Ciencia Ficción", null, 4, null), new Genre("comedia", "Comedia", null, 4, null), new Genre("deportes", "Deportes", null, 4, null), new Genre("detectives", "Detectives", null, 4, null), new Genre("drama", "Drama", null, 4, null), new Genre("ecchi", "Ecchi", null, 4, null), new Genre("elenco-adulto", "Elenco Adulto", null, 4, null), new Genre("escolares", "Escolares", null, 4, null), new Genre("espacial", "Espacial", null, 4, null), new Genre("fantasia", "Fantasía", null, 4, null), new Genre("gore", "Gore", null, 4, null), new Genre("gourmet", "Gourmet", null, 4, null), new Genre("harem", "Harem", null, 4, null), new Genre("historico", "Histórico", null, 4, null), new Genre("idols-hombre", "Idols (Hombre)", null, 4, null), new Genre("idols-mujer", "Idols (Mujer)", null, 4, null), new Genre("infantil", "Infantil", null, 4, null), new Genre("isekai", "Isekai", null, 4, null), new Genre("josei", "Josei", null, 4, null), new Genre("juegos-estrategia", "Juegos Estrategia", null, 4, null), new Genre("mahou-shoujo", "Mahou Shoujo", null, 4, null), new Genre("mecha", "Mecha", null, 4, null), new Genre("militar", "Militar", null, 4, null), new Genre("misterio", "Misterio", null, 4, null), new Genre("mitologia", "Mitología", null, 4, null), new Genre("musica", "Música", null, 4, null), new Genre("parodia", "Parodia", null, 4, null), new Genre("psicologico", "Psicológico", null, 4, null), new Genre("recuentos-de-la-vida", "Recuentos de la vida", null, 4, null), new Genre("romance", "Romance", null, 4, null), new Genre("samurai", "Samurai", null, 4, null), new Genre("seinen", "Seinen", null, 4, null), new Genre("shoujo", "Shoujo", null, 4, null), new Genre("shoujo-ai", "Shoujo Ai", null, 4, null), new Genre("shounen", "Shounen", null, 4, null), new Genre("shounen-ai", "Shounen Ai", null, 4, null), new Genre("sobrenatural", "Sobrenatural", null, 4, null), new Genre("superpoderes", "Superpoderes", null, 4, null), new Genre("suspenso", "Suspenso", null, 4, null), new Genre("terror", "Terror", null, 4, null), new Genre("vampiros", "Vampiros", null, 4, null));
                }
                if (i <= 1) {
                    AnimeAv1Service animeAv1Service = service;
                    c00411.label = 1;
                    objSearch = animeAv1Service.search(str, i, c00411);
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
            f11 f11VarA0 = ((bx0) objSearch).a0("article");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("a[href]");
                Object movie = null;
                String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
                if (strH != null) {
                    String strH0 = c24.h0(strH, "/");
                    c11 c11VarB1 = c11Var.b0("h3");
                    String strD1 = c11VarB1 != null ? c11VarB1.d0() : null;
                    if (strD1 == null) {
                        strD1 = "";
                    }
                    String str3 = strD1;
                    c11 c11VarB2 = c11Var.b0("img");
                    String strH2 = c11VarB2 != null ? c11VarB2.h("src") : null;
                    c11 c11VarB3 = c11Var.b0("div.bg-line");
                    String string = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) ? null : c24.p0(strD0).toString();
                    if (strH2 == null || !k24.u(strH2, "http", false)) {
                        if (strH2 != null) {
                            movie = INSTANCE.getBaseUrl() + strH2;
                        }
                        str2 = movie;
                    } else {
                        str2 = strH2;
                    }
                    movie = xv1.a(string, "Película") ? new Movie(strH0, str3, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130812, null) : new TvShow(strH0, str3, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261884, null);
                }
                if (movie != null) {
                    arrayList.add(movie);
                }
            }
            return arrayList;
        } catch (Exception unused) {
        }
    }
}
