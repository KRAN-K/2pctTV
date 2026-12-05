package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.Keys;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.df1;
import defpackage.ew2;
import defpackage.f11;
import defpackage.hl0;
import defpackage.i24;
import defpackage.i91;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kc1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.mv1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.p66;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.th3;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tl3;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.u02;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.yg;
import defpackage.z82;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CB01Provider implements Provider {
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36";
    public static final CB01Provider INSTANCE;
    private static final String USER_AGENT = "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String baseUrl;
    private static final String language;
    private static final String name;
    private static final CB01Service service;
    private static final StayService stayService;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface CB01Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final CB01Service build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2VarE;
                return (CB01Service) t00.i(r74VarF, CB01Service.class, "create(...)");
            }
        }

        @tk1({CB01Provider.USER_AGENT})
        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1("page/{page}/")
        Object getMovies(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1("serietv/page/{page}/")
        Object getTvShows(@tx2(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1("serietv/")
        Object getTvShows(qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1("page/{page}/")
        Object searchMovies(@tx2(TMDb3.Params.Key.PAGE) int i, @me3("s") String str, qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1(".")
        Object searchMovies(@me3("s") String str, qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1("serietv/page/{page}/")
        Object searchTvShows(@tx2(TMDb3.Params.Key.PAGE) int i, @me3("s") String str, qj0<? super bx0> qj0Var);

        @tk1({CB01Provider.USER_AGENT})
        @mg1("serietv/")
        Object searchTvShows(@me3("s") String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface StayService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final StayService build() {
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f("https://stayonline.pro/");
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2VarE;
                return (StayService) t00.i(r74VarF, StayService.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object postAjax$default(StayService stayService, String str, String str2, String str3, String str4, String str5, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postAjax");
                }
                if ((i & 4) != 0) {
                    str3 = "";
                }
                return stayService.postAjax(str, str2, str3, str4, str5, qj0Var);
            }
        }

        @ew2
        @kc1
        Object postAjax(@qv4 String str, @i91(TranslateLanguage.INDONESIAN) String str2, @i91("ref") String str3, @mk1("User-Agent") String str4, @mk1("Referer") String str5, qj0<? super tl3<wl3>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {480, 508, 509, 515, 527}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {601}, m = "getGenre")
    public static final class C01071 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01071(qj0<? super C01071> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {227}, m = "getHome")
    public static final class C01081 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01081(qj0<? super C01081> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {309, 318}, m = "getMovie")
    public static final class C01091 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C01091(qj0<? super C01091> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {292, 292}, m = "getMovies")
    public static final class C01101 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01101(qj0<? super C01101> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {738, 786, 805, 814, 830, 844, 866, 885, 894}, m = "getServers")
    public static final class C01111 extends sj0 {
        int I$0;
        int I$1;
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

        public C01111(qj0<? super C01111> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {340, 348, 435}, m = "getTvShow")
    public static final class C01121 extends sj0 {
        int I$0;
        int I$1;
        int I$2;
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

        public C01121(qj0<? super C01121> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE}, m = "getTvShows")
    public static final class C01131 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01131(qj0<? super C01131> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$hmacSHA256$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C01141 extends u02 implements df1 {
        public static final C01141 INSTANCE = new C01141();

        public C01141() {
            super(1);
        }

        public final CharSequence invoke(byte b) {
            return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        }

        @Override // defpackage.df1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).byteValue());
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$resolveMaxstreamUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {626}, m = "resolveMaxstreamUrl")
    public static final class C01151 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01151(qj0<? super C01151> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.resolveMaxstreamUrl(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CB01Provider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.CB01Provider", f = "CB01Provider.kt", l = {247, 274, 274, 281, 281}, m = "search")
    public static final class C01161 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01161(qj0<? super C01161> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CB01Provider.this.search(null, 0, this);
        }
    }

    static {
        CB01Provider cB01Provider = new CB01Provider();
        INSTANCE = cB01Provider;
        name = "CB01";
        baseUrl = "https://cb01one.xyz";
        language = TranslateLanguage.ITALIAN;
        service = CB01Service.Companion.build(cB01Provider.getBaseUrl());
        stayService = StayService.Companion.build();
    }

    private CB01Provider() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String callUprotApi(String str, String str2) {
        String str3;
        String str4 = str;
        String str5 = "|";
        String str6 = "https://maxstream.video/emihiuhi/";
        tt2 tt2VarA = ae3.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(15L, timeUnit);
        tt2VarA.e(15L, timeUnit);
        ut2 ut2Var = new ut2(tt2VarA);
        try {
            Keys keys = Keys.INSTANCE;
            String uprotDirectApiBase = keys.getUprotDirectApiBase();
            String uprotDirectKey = keys.getUprotDirectKey();
            if (c24.J(uprotDirectApiBase) || c24.J(uprotDirectKey)) {
                str3 = null;
            } else {
                str3 = null;
                try {
                    String str7 = uprotDirectApiBase + (xv1.a(str2, "msi") ? "api_msi_dec.php" : "api_ms_dec.php") + "?fc=" + str4 + "&key=" + uprotDirectKey;
                    ck3 ck3Var = new ck3();
                    ck3Var.h(str7);
                    ck3Var.d("Accept-Language", TranslateLanguage.ITALIAN);
                    ck3Var.d("Sec-Fetch-Dest", "empty");
                    ck3Var.d("Sec-Fetch-Mode", "no-cors");
                    ck3Var.d("Sec-Fetch-Site", "none");
                    ck3Var.d("User-Agent", "Mozilla/5.0 (Linux; Android 9.0; SM-G930V Build/NRD90M) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/59.0.3071.125 Mobile Safari/537.36");
                    ck3Var.d("X-Requested-With", "");
                    ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
                    if (ul3VarG.f()) {
                        wl3 wl3Var = ul3VarG.X;
                        String string = wl3Var != null ? c24.p0(wl3Var.q()).toString() : null;
                        if (string == null) {
                            string = "";
                        }
                        if (!c24.J(string) && !string.equals("not found") && !c24.w(string, "<", false) && !c24.w(string, " ", false)) {
                            return "https://maxstream.video/emihiuhi/".concat(string);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
        try {
            Keys keys2 = Keys.INSTANCE;
            String uprotApiBase = keys2.getUprotApiBase();
            String uprotSignKey = keys2.getUprotSignKey();
            if (!c24.J(uprotApiBase) && !c24.J(uprotSignKey)) {
                long jLongValue = 0;
                int i = 0;
                while (i < 2) {
                    int i2 = i;
                    long j = 1000;
                    long jCurrentTimeMillis = (System.currentTimeMillis() / j) + jLongValue;
                    String str8 = str6;
                    String str9 = str5;
                    String str10 = uprotApiBase + str4 + "&t=" + str2 + "&ts=" + jCurrentTimeMillis + "&v=1&sig=" + INSTANCE.hmacSHA256(str4 + str5 + str2 + str5 + jCurrentTimeMillis, uprotSignKey);
                    ck3 ck3Var2 = new ck3();
                    ck3Var2.h(str10);
                    ck3Var2.d("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/53.0.2785.101 Safari/537.36");
                    ck3Var2.d("X-Requested-With", "");
                    ck3Var2.d("Accept-Language", TranslateLanguage.ITALIAN);
                    ul3 ul3VarG2 = ut2Var.b(ck3Var2.b()).g();
                    if (!ul3VarG2.f()) {
                        break;
                    }
                    wl3 wl3Var2 = ul3VarG2.X;
                    String string2 = wl3Var2 != null ? c24.p0(wl3Var2.q()).toString() : str3;
                    if (string2 == null) {
                        string2 = "";
                    }
                    if (!k24.u(string2, "MSDEC_TS", false) || i2 != 0) {
                        if (c24.J(string2) || c24.w(string2, "<", false) || c24.w(string2, " ", false)) {
                            break;
                            break;
                            break;
                        }
                        return str8 + string2;
                    }
                    String str11 = (String) ic0.W(1, c24.a0(string2, new String[]{" "}, 0, 6));
                    Long l = str11 != null ? j24.l(str11) : str3;
                    if (l != 0) {
                        jLongValue = l.longValue() - (System.currentTimeMillis() / j);
                    }
                    i = i2 + 1;
                    str4 = str;
                    str6 = str8;
                    str5 = str9;
                }
            }
        } catch (Exception unused3) {
        }
        return str3;
    }

    public static /* synthetic */ String callUprotApi$default(CB01Provider cB01Provider, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = TranslateLanguage.MALAY;
        }
        return cB01Provider.callUprotApi(str, str2);
    }

    private final String cleanTitle(String str) {
        String strReplaceAll = t00.y("\\s*\\(\\d{4}\\)\\s*$", "compile(...)", str, "input", str).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        ni3 ni3Var = ni3.IGNORE_CASE;
        int iY = hl0.y(2);
        Pattern patternCompile = Pattern.compile("\\s*\\[\\s*hd\\s*(?:/3d)?\\s*\\]", iY);
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll2 = patternCompile.matcher(strReplaceAll).replaceAll("");
        xv1.e(strReplaceAll2, "replaceAll(...)");
        String strF = new mi3("\\s*[–-]\\s*\\d+[x×]\\d+(?:[./]\\d+)*\\s*[–-]\\s*([A-Za-z][A-Za-z -]{1,})\\s*$", ni3Var).f(strReplaceAll2, CB01Provider$cleanTitle$cleanedEpisode$1.INSTANCE);
        Pattern patternCompile2 = Pattern.compile("\\s*[–-]\\s*Stagione\\s+\\d+\\s*[–-]\\s*COMPLETA\\s*$", iY);
        xv1.e(patternCompile2, "compile(...)");
        xv1.f(strF, "input");
        String strReplaceAll3 = patternCompile2.matcher(strF).replaceAll("");
        xv1.e(strReplaceAll3, "replaceAll(...)");
        return c24.p0(strReplaceAll3).toString();
    }

    private static final void getServers$addServer(th3 th3Var, String str, th3 th3Var2, List<Video.Server> list, List<Video.Server> list2, List<Video.Server> list3, String str2) {
        if (th3Var.R && !k24.m(str, "3D", true)) {
            str = str.concat(" 3D");
        } else if (th3Var2.R && !k24.m(str, "HD", true)) {
            str = str.concat(" HD");
        }
        Video.Server server = new Video.Server(str2, str, str2);
        if (th3Var.R) {
            list.add(server);
        } else if (th3Var2.R) {
            list2.add(server);
        } else {
            list3.add(server);
        }
    }

    private final String hmacSHA256(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        Charset charset = u80.a;
        byte[] bytes = str2.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        byte[] bytes2 = str.getBytes(charset);
        xv1.e(bytes2, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes2);
        xv1.e(bArrDoFinal, "doFinal(...)");
        return yg.x(bArrDoFinal, C01141.INSTANCE);
    }

    private final List<Genre> parseGenresText(String str, boolean z) {
        List listP;
        List listP2;
        if (z) {
            ni3 ni3Var = ni3.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("\\s*[–-]\\s*DURATA", hl0.y(2));
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str, "input");
            c24.W(0);
            Matcher matcher = patternCompile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(iEnd, str.length()).toString());
                listP2 = arrayList;
            } else {
                listP2 = v66.p(str.toString());
            }
            String str2 = (String) ic0.V(listP2);
            if (str2 != null) {
                str = str2;
            }
        }
        String strReplaceAll = t00.y("\\s*\\(\\d{4}[^)]*\\)\\s*$", "compile(...)", str, "input", str).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        String string = c24.p0(strReplaceAll).toString();
        Pattern patternCompile2 = Pattern.compile("\\s*/\\s*");
        xv1.e(patternCompile2, "compile(...)");
        xv1.f(string, "input");
        c24.W(0);
        Matcher matcher2 = patternCompile2.matcher(string);
        if (matcher2.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int iEnd2 = 0;
            do {
                arrayList2.add(string.subSequence(iEnd2, matcher2.start()).toString());
                iEnd2 = matcher2.end();
            } while (matcher2.find());
            arrayList2.add(string.subSequence(iEnd2, string.length()).toString());
            listP = arrayList2;
        } else {
            listP = v66.p(string.toString());
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(listP, 10));
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            arrayList3.add(c24.p0((String) it.next()).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList(kc0.B(arrayList4, 10));
        int size2 = arrayList4.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList4.get(i2);
            i2++;
            String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() > 0) {
                StringBuilder sb = new StringBuilder();
                char cCharAt = lowerCase.charAt(0);
                sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.e(cCharAt) : String.valueOf(cCharAt)));
                String strSubstring = lowerCase.substring(1);
                xv1.e(strSubstring, "substring(...)");
                sb.append(strSubstring);
                lowerCase = sb.toString();
            }
            String str3 = lowerCase;
            arrayList5.add(new Genre(str3, str3, null, 4, null));
        }
        return arrayList5;
    }

    private final Movie parseHomeMovie(c11 c11Var) {
        c11 c11VarB0 = c11Var.b0("h3.card-title a[href]");
        if (c11VarB0 == null) {
            return null;
        }
        String strO = cd2.o(c11VarB0, "href", "attr(...)");
        String strM = t00.m(c11VarB0, "text(...)");
        String strCleanTitle = cleanTitle(strM);
        c11 c11VarB1 = c11Var.b0(".card-image img[src]");
        String strH = c11VarB1 != null ? c11VarB1.h("src") : null;
        if (strH == null) {
            strH = "";
        }
        String str = strH;
        String str2 = (c24.w(strM, "[HD]", true) || c24.w(strM, "[HD/3D]", true)) ? "HD" : null;
        if (c24.J(strO) || c24.J(strCleanTitle)) {
            return null;
        }
        return new Movie(strO, strCleanTitle, null, null, null, null, str2, null, str, null, null, null, null, null, null, null, false, 130748, null);
    }

    private final TvShow parseHomeTvShow(c11 c11Var) {
        c11 c11VarB0 = c11Var.b0("h3.card-title a[href]");
        if (c11VarB0 == null) {
            return null;
        }
        String strO = cd2.o(c11VarB0, "href", "attr(...)");
        String strM = t00.m(c11VarB0, "text(...)");
        String strCleanTitle = cleanTitle(strM);
        c11 c11VarB1 = c11Var.b0(".card-image img[src]");
        String strH = c11VarB1 != null ? c11VarB1.h("src") : null;
        if (strH == null) {
            strH = "";
        }
        String str = strH;
        String str2 = (c24.w(strM, "[HD]", true) || c24.w(strM, "[HD/3D]", true)) ? "HD" : null;
        if (c24.J(strO) || c24.J(strCleanTitle)) {
            return null;
        }
        return new TvShow(strO, strCleanTitle, null, null, null, null, str2, null, str, null, null, null, null, null, null, null, null, false, 261820, null);
    }

    private final Movie parseLatestMovie(c11 c11Var) {
        c11 c11VarB0 = c11Var.b0("h3.rpwe-title a[href]");
        if (c11VarB0 != null) {
            String strO = cd2.o(c11VarB0, "href", "attr(...)");
            String strM = t00.m(c11VarB0, "text(...)");
            String strCleanTitle = cleanTitle(strM);
            c11 c11VarB1 = c11Var.b0("img.rpwe-thumb");
            String strH = c11VarB1 != null ? c11VarB1.h("src") : null;
            if (strH == null) {
                strH = "";
            }
            String strQ = k24.q(strH, "-60x90", "", false);
            String str = (c24.w(strM, "[HD]", true) || c24.w(strM, "[HD/3D]", true)) ? "HD" : null;
            if (!c24.J(strO) && !c24.J(strCleanTitle)) {
                return new Movie(strO, strCleanTitle, null, null, null, null, str, null, strQ, null, null, null, null, null, null, null, false, 130748, null);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object resolveMaxstreamUrl(String str, boolean z, qj0<? super String> qj0Var) {
        C01151 c01151;
        String str2;
        CB01Provider cB01Provider;
        String str3;
        if (qj0Var instanceof C01151) {
            c01151 = (C01151) qj0Var;
            int i = c01151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01151.label = i - Integer.MIN_VALUE;
            } else {
                c01151 = new C01151(qj0Var);
            }
        } else {
            c01151 = new C01151(qj0Var);
        }
        Object page = c01151.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01151.label;
        if (i2 == 0) {
            o56.d(page);
            if (z || c24.w(str, "/msfi/", true)) {
                Matcher matcherY = t00.y("/ms[a-zA-Z]+/([A-Za-z0-9+/=]+)", "compile(...)", str, "input", str);
                xv1.e(matcherY, "matcher(...)");
                b92 b92VarA = b56.a(matcherY, 0, str);
                if (b92VarA != null && (str2 = (String) ic0.W(1, b92VarA.a())) != null) {
                    return callUprotApi(str2, "msi");
                }
            } else {
                String strQ = k24.q(str, "/msf/", "/mse/", false);
                try {
                    CB01Service cB01Service = service;
                    c01151.L$0 = this;
                    c01151.L$1 = str;
                    c01151.label = 1;
                    page = cB01Service.getPage(strQ, c01151);
                    if (page == tk0Var) {
                        return tk0Var;
                    }
                    cB01Provider = this;
                } catch (Exception unused) {
                    cB01Provider = this;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) c01151.L$1;
        cB01Provider = (CB01Provider) c01151.L$0;
        try {
            o56.d(page);
        } catch (Exception unused2) {
        }
        String strV = ((bx0) page).V();
        Pattern patternCompile = Pattern.compile("decodedBaseUrl\\s*=\\s*atob\\([\"']([^\"']+)[\"']\\)");
        xv1.e(patternCompile, "compile(...)");
        xv1.c(strV);
        Matcher matcher = patternCompile.matcher(strV);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA2 = b56.a(matcher, 0, strV);
        String str4 = b92VarA2 != null ? (String) ic0.W(1, b92VarA2.a()) : null;
        Pattern patternCompile2 = Pattern.compile("decodedEncryptedVal\\s*=\\s*atob\\([\"']([^\"']+)[\"']\\)");
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher2 = patternCompile2.matcher(strV);
        xv1.e(matcher2, "matcher(...)");
        b92 b92VarA3 = b56.a(matcher2, 0, strV);
        String str5 = b92VarA3 != null ? (String) ic0.W(1, b92VarA3.a()) : null;
        if (str4 != null && !c24.J(str4) && str5 != null && !c24.J(str5)) {
            byte[] bArrDecode = Base64.decode(str4, 0);
            xv1.e(bArrDecode, "decode(...)");
            Charset charset = u80.a;
            String str6 = new String(bArrDecode, charset);
            byte[] bArrDecode2 = Base64.decode(str5, 0);
            xv1.e(bArrDecode2, "decode(...)");
            String strConcat = str6.concat(new String(bArrDecode2, charset));
            if (!c24.J(strConcat)) {
                return strConcat;
            }
        }
        Matcher matcherY2 = t00.y("/ms[a-zA-Z]+/([A-Za-z0-9+/=]+)", "compile(...)", str, "input", str);
        xv1.e(matcherY2, "matcher(...)");
        b92 b92VarA4 = b56.a(matcherY2, 0, str);
        if (b92VarA4 != null && (str3 = (String) ic0.W(1, b92VarA4.a())) != null) {
            return cB01Provider.callUprotApi(str3, TranslateLanguage.MALAY);
        }
        return null;
    }

    public static /* synthetic */ Object resolveMaxstreamUrl$default(CB01Provider cB01Provider, String str, boolean z, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return cB01Provider.resolveMaxstreamUrl(str, z, qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x030e  */
    /* JADX WARN: Code duplicated, block: B:112:0x031b  */
    /* JADX WARN: Code duplicated, block: B:115:0x031f  */
    /* JADX WARN: Code duplicated, block: B:118:0x032b  */
    /* JADX WARN: Code duplicated, block: B:120:0x032e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0333  */
    /* JADX WARN: Code duplicated, block: B:123:0x0336  */
    /* JADX WARN: Code duplicated, block: B:126:0x0356  */
    /* JADX WARN: Code duplicated, block: B:128:0x035e  */
    /* JADX WARN: Code duplicated, block: B:132:0x036c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0381  */
    /* JADX WARN: Code duplicated, block: B:137:0x0390  */
    /* JADX WARN: Code duplicated, block: B:139:0x0393  */
    /* JADX WARN: Code duplicated, block: B:198:0x04d7 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:200:0x04ef A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0522 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0527  */
    /* JADX WARN: Code duplicated, block: B:210:0x052a A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0588 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:226:0x058d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0598 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:237:0x05c3 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:241:0x05cd A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:243:0x05d3 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:246:0x05e8 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:247:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:249:0x05f3 A[Catch: Exception -> 0x062b, TryCatch #0 {Exception -> 0x062b, blocks: (B:19:0x0055, B:146:0x03ba, B:150:0x03d3, B:152:0x03e1, B:154:0x03e7, B:158:0x03f6, B:160:0x0413, B:162:0x042a, B:164:0x0437, B:167:0x043f, B:169:0x0447, B:173:0x0459, B:175:0x0466, B:177:0x0470, B:179:0x0478, B:181:0x047e, B:185:0x048c, B:187:0x0496, B:189:0x049c, B:196:0x04bc, B:198:0x04d7, B:200:0x04ef, B:203:0x0517, B:254:0x0618, B:207:0x0522, B:227:0x058e, B:228:0x0592, B:230:0x0598, B:235:0x05ab, B:237:0x05c3, B:246:0x05e8, B:249:0x05f3, B:251:0x05fc, B:241:0x05cd, B:243:0x05d3, B:210:0x052a, B:212:0x0543, B:214:0x0550, B:216:0x0556, B:217:0x055b, B:219:0x0572, B:221:0x057f, B:225:0x0588, B:191:0x04a6, B:193:0x04ae, B:195:0x04b4, B:256:0x0624, B:257:0x0629, B:142:0x03a1), top: B:294:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:250:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:262:0x063d  */
    /* JADX WARN: Code duplicated, block: B:264:0x065d  */
    /* JADX WARN: Code duplicated, block: B:287:0x06e2 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:290:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:303:0x05a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x06ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x01ca A[EDGE_INSN: B:311:0x01ca->B:68:0x01ca BREAK  A[LOOP:5: B:54:0x0175->B:66:0x01bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x016d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0177  */
    /* JADX WARN: Code duplicated, block: B:60:0x0198  */
    /* JADX WARN: Code duplicated, block: B:62:0x019b  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bf A[LOOP:5: B:54:0x0175->B:66:0x01bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Instruction removed from duplicated block: B:243:0x05d3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        CB01Provider cB01Provider;
        String str2;
        Integer num;
        int i;
        int size;
        int i2;
        f11 f11Var;
        Object obj;
        c11 c11Var;
        c11 c11Var2;
        int i3;
        int i4;
        c11 c11VarB0;
        String string;
        Pattern patternCompile;
        String strD0;
        int iIntValue;
        String str3;
        String str4;
        String str5;
        int i5;
        String str6;
        String str7;
        c11 c11Var3;
        CB01Provider cB01Provider2;
        TvShow tvShow;
        Object tvShow$default;
        int i6;
        int i7;
        CB01Provider cB01Provider3;
        String str8;
        String str9;
        Integer numK;
        String strD1;
        String str10;
        Object tvShow$default2;
        int i8;
        int iIntValue2;
        String str11;
        TvShow tvShow2;
        CB01Provider cB01Provider4;
        c11 c11Var4;
        TvShow tvShow3;
        int i9;
        List list;
        String str12;
        String str13;
        c11 c11Var5;
        Integer num2;
        c11 c11VarB1;
        c11 c11Var6;
        String str14;
        String string2;
        String str15;
        String str16;
        f11 f11VarA0;
        ArrayList arrayListU;
        int size2;
        int i10;
        b92 b92VarA;
        Episode episode;
        String str17;
        Integer numK2;
        Object next;
        List list2;
        String strH;
        int i11;
        List list3;
        String strH2;
        Episode episode2;
        b92 b92VarA2;
        b92 b92VarA3;
        Integer numK3;
        int iIntValue3;
        String str18;
        String str19;
        Integer numK4;
        Iterator it;
        Object next2;
        Episode episode3;
        String str20;
        String poster;
        String overview;
        String title;
        Integer numK5;
        String strH3;
        String strD2;
        String str21;
        String strD3;
        int iY = hl0.y(2);
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i12 = anonymousClass1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i12 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object episodesBySeason = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i13 = anonymousClass2.label;
        j21 j21Var = j21.R;
        String str22 = "";
        String str23 = "href";
        try {
            if (i13 == 0) {
                o56.d(episodesBySeason);
                String strI0 = c24.i0(str, "#s", str);
                String strF0 = c24.f0(str, "#s", str);
                String strI1 = c24.i0(strF0, "#w", strF0);
                Integer numK6 = j24.k(c24.i0(strI1, "-e", strI1));
                int iIntValue4 = numK6 != null ? numK6.intValue() : 1;
                Integer numK7 = c24.w(strF0, "#w", false) ? j24.k(c24.f0(strF0, "#w", strF0)) : null;
                CB01Service cB01Service = service;
                anonymousClass2.L$0 = this;
                anonymousClass2.L$1 = strI0;
                anonymousClass2.L$2 = numK7;
                anonymousClass2.I$0 = iIntValue4;
                anonymousClass2.label = 1;
                Object page = cB01Service.getPage(strI0, anonymousClass2);
                if (page != tk0Var) {
                    cB01Provider = this;
                    str2 = strI0;
                    episodesBySeason = page;
                    num = numK7;
                    i = iIntValue4;
                }
                return tk0Var;
            }
            if (i13 == 1) {
                i = anonymousClass2.I$0;
                num = (Integer) anonymousClass2.L$2;
                String str24 = (String) anonymousClass2.L$1;
                CB01Provider cB01Provider5 = (CB01Provider) anonymousClass2.L$0;
                o56.d(episodesBySeason);
                str2 = str24;
                cB01Provider = cB01Provider5;
            } else {
                if (i13 == 2) {
                    i7 = anonymousClass2.I$1;
                    i6 = anonymousClass2.I$0;
                    c11 c11Var7 = (c11) anonymousClass2.L$3;
                    str8 = (String) anonymousClass2.L$2;
                    str2 = (String) anonymousClass2.L$1;
                    cB01Provider3 = (CB01Provider) anonymousClass2.L$0;
                    o56.d(episodesBySeason);
                    c11Var3 = c11Var7;
                    str3 = "compile(...)";
                    str5 = "#s";
                    str4 = "matcher(...)";
                    tvShow$default = episodesBySeason;
                    i5 = 3;
                    int i14 = i6;
                    iIntValue = i7;
                    i = i14;
                    String str25 = str8;
                    tvShow = (TvShow) tvShow$default;
                    str7 = str2;
                    cB01Provider2 = cB01Provider3;
                    str6 = str25;
                    TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                    String language2 = cB01Provider2.getLanguage();
                    anonymousClass2.L$0 = cB01Provider2;
                    anonymousClass2.L$1 = str7;
                    anonymousClass2.L$2 = c11Var3;
                    anonymousClass2.L$3 = tvShow;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.I$1 = iIntValue;
                    anonymousClass2.label = i5;
                    str10 = str7;
                    tvShow$default2 = TmdbUtils.getTvShow$default(tmdbUtils, str6, null, language2, anonymousClass2, 2, null);
                    if (tvShow$default2 != tk0Var) {
                        i8 = i;
                        iIntValue2 = iIntValue;
                        str11 = str10;
                        episodesBySeason = tvShow$default2;
                        tvShow2 = tvShow;
                        cB01Provider4 = cB01Provider2;
                        c11Var4 = c11Var3;
                        tvShow3 = (TvShow) episodesBySeason;
                        if (tvShow2 != null) {
                            tvShow3 = tvShow2;
                        }
                        if (tvShow2 == null) {
                            num2 = new Integer(iIntValue2);
                            if (num2.intValue() <= 0) {
                                num2 = null;
                            }
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = i8;
                            }
                        }
                        if (tvShow3 != null) {
                            i9 = i8;
                            list = j21Var;
                            str12 = str11;
                            c11VarB1 = c11Var4.b0("div.sp-body");
                            if (c11VarB1 != null) {
                                f11 f11VarA1 = c11VarB1.a0("a[href*=/msfld/]");
                                xv1.e(f11VarA1, "select(...)");
                                c11Var6 = (c11) ic0.V(f11VarA1);
                                str14 = str23;
                                if (c11Var6 != null) {
                                    string2 = null;
                                } else {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                }
                                str15 = str4;
                                str16 = str3;
                                f11VarA0 = c11VarB1.a0("p");
                                arrayListU = t00.u(f11VarA0, "select(...)");
                                size2 = f11VarA0.size();
                                i10 = 0;
                                while (i10 < size2) {
                                    Object obj2 = f11VarA0.get(i10);
                                    i10++;
                                    String strM = t00.m((c11) obj2, "text(...)");
                                    Matcher matcherY = t00.y("(\\d+)[x×](\\d+)", str16, strM, "input", strM);
                                    xv1.e(matcherY, str15);
                                    b92VarA = b56.a(matcherY, 0, strM);
                                    if (b92VarA != null) {
                                    }
                                    episode = null;
                                    if (episode != null) {
                                        arrayListU.add(episode);
                                    }
                                    str5 = str5;
                                }
                                return arrayListU;
                            }
                            return j21Var;
                        }
                        TmdbUtils tmdbUtils2 = TmdbUtils.INSTANCE;
                        String id = tvShow3.getId();
                        String language3 = cB01Provider4.getLanguage();
                        anonymousClass2.L$0 = str11;
                        anonymousClass2.L$1 = c11Var4;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.I$0 = i8;
                        anonymousClass2.label = 4;
                        episodesBySeason = tmdbUtils2.getEpisodesBySeason(id, iIntValue2, language3, anonymousClass2);
                        if (episodesBySeason != tk0Var) {
                            str13 = str11;
                            i9 = i8;
                            c11Var5 = c11Var4;
                            list = (List) episodesBySeason;
                            c11Var4 = c11Var5;
                            str12 = str13;
                            c11VarB1 = c11Var4.b0("div.sp-body");
                            if (c11VarB1 != null) {
                                f11 f11VarA2 = c11VarB1.a0("a[href*=/msfld/]");
                                xv1.e(f11VarA2, "select(...)");
                                c11Var6 = (c11) ic0.V(f11VarA2);
                                str14 = str23;
                                if (c11Var6 != null) {
                                    string2 = null;
                                } else {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                }
                                str15 = str4;
                                str16 = str3;
                                f11VarA0 = c11VarB1.a0("p");
                                arrayListU = t00.u(f11VarA0, "select(...)");
                                size2 = f11VarA0.size();
                                i10 = 0;
                                while (i10 < size2) {
                                    Object obj3 = f11VarA0.get(i10);
                                    i10++;
                                    String strM2 = t00.m((c11) obj3, "text(...)");
                                    Matcher matcherY2 = t00.y("(\\d+)[x×](\\d+)", str16, strM2, "input", strM2);
                                    xv1.e(matcherY2, str15);
                                    b92VarA = b56.a(matcherY2, 0, strM2);
                                    if (b92VarA != null) {
                                    }
                                    episode = null;
                                    if (episode != null) {
                                        arrayListU.add(episode);
                                    }
                                    str5 = str5;
                                }
                                return arrayListU;
                            }
                            return j21Var;
                        }
                    }
                    return tk0Var;
                }
                if (i13 == 3) {
                    iIntValue2 = anonymousClass2.I$1;
                    i8 = anonymousClass2.I$0;
                    tvShow2 = (TvShow) anonymousClass2.L$3;
                    c11Var4 = (c11) anonymousClass2.L$2;
                    str11 = (String) anonymousClass2.L$1;
                    cB01Provider4 = (CB01Provider) anonymousClass2.L$0;
                    o56.d(episodesBySeason);
                    str23 = str23;
                    str3 = "compile(...)";
                    str5 = "#s";
                    str4 = "matcher(...)";
                    str22 = "";
                    tvShow3 = (TvShow) episodesBySeason;
                    if (tvShow2 != null) {
                        tvShow3 = tvShow2;
                    }
                    if (tvShow2 == null) {
                        num2 = new Integer(iIntValue2);
                        if (num2.intValue() <= 0) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = i8;
                        }
                    }
                    if (tvShow3 != null) {
                        i9 = i8;
                        list = j21Var;
                        str12 = str11;
                        c11VarB1 = c11Var4.b0("div.sp-body");
                        if (c11VarB1 != null) {
                            f11 f11VarA3 = c11VarB1.a0("a[href*=/msfld/]");
                            xv1.e(f11VarA3, "select(...)");
                            c11Var6 = (c11) ic0.V(f11VarA3);
                            str14 = str23;
                            if (c11Var6 != null) {
                                string2 = null;
                            } else {
                                string2 = null;
                            }
                            if (string2 == null) {
                            }
                            str15 = str4;
                            str16 = str3;
                            f11VarA0 = c11VarB1.a0("p");
                            arrayListU = t00.u(f11VarA0, "select(...)");
                            size2 = f11VarA0.size();
                            i10 = 0;
                            while (i10 < size2) {
                                Object obj4 = f11VarA0.get(i10);
                                i10++;
                                String strM3 = t00.m((c11) obj4, "text(...)");
                                Matcher matcherY3 = t00.y("(\\d+)[x×](\\d+)", str16, strM3, "input", strM3);
                                xv1.e(matcherY3, str15);
                                b92VarA = b56.a(matcherY3, 0, strM3);
                                if (b92VarA != null) {
                                }
                                episode = null;
                                if (episode != null) {
                                    arrayListU.add(episode);
                                }
                                str5 = str5;
                            }
                            return arrayListU;
                        }
                        return j21Var;
                    }
                    TmdbUtils tmdbUtils3 = TmdbUtils.INSTANCE;
                    String id2 = tvShow3.getId();
                    String language4 = cB01Provider4.getLanguage();
                    anonymousClass2.L$0 = str11;
                    anonymousClass2.L$1 = c11Var4;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.I$0 = i8;
                    anonymousClass2.label = 4;
                    episodesBySeason = tmdbUtils3.getEpisodesBySeason(id2, iIntValue2, language4, anonymousClass2);
                    if (episodesBySeason != tk0Var) {
                        str13 = str11;
                        i9 = i8;
                        c11Var5 = c11Var4;
                        list = (List) episodesBySeason;
                        c11Var4 = c11Var5;
                        str12 = str13;
                        c11VarB1 = c11Var4.b0("div.sp-body");
                        if (c11VarB1 != null) {
                            f11 f11VarA4 = c11VarB1.a0("a[href*=/msfld/]");
                            xv1.e(f11VarA4, "select(...)");
                            c11Var6 = (c11) ic0.V(f11VarA4);
                            str14 = str23;
                            if (c11Var6 != null) {
                                string2 = null;
                            } else {
                                string2 = null;
                            }
                            if (string2 == null) {
                            }
                            str15 = str4;
                            str16 = str3;
                            f11VarA0 = c11VarB1.a0("p");
                            arrayListU = t00.u(f11VarA0, "select(...)");
                            size2 = f11VarA0.size();
                            i10 = 0;
                            while (i10 < size2) {
                                Object obj5 = f11VarA0.get(i10);
                                i10++;
                                String strM4 = t00.m((c11) obj5, "text(...)");
                                Matcher matcherY4 = t00.y("(\\d+)[x×](\\d+)", str16, strM4, "input", strM4);
                                xv1.e(matcherY4, str15);
                                b92VarA = b56.a(matcherY4, 0, strM4);
                                if (b92VarA != null) {
                                }
                                episode = null;
                                if (episode != null) {
                                    arrayListU.add(episode);
                                }
                                str5 = str5;
                            }
                            return arrayListU;
                        }
                        return j21Var;
                    }
                    return tk0Var;
                }
                if (i13 == 4) {
                    i9 = anonymousClass2.I$0;
                    c11Var5 = (c11) anonymousClass2.L$1;
                    str13 = (String) anonymousClass2.L$0;
                    o56.d(episodesBySeason);
                    str23 = str23;
                    str3 = "compile(...)";
                    str5 = "#s";
                    str4 = "matcher(...)";
                    str22 = "";
                    list = (List) episodesBySeason;
                    c11Var4 = c11Var5;
                    str12 = str13;
                    c11VarB1 = c11Var4.b0("div.sp-body");
                    if (c11VarB1 != null) {
                        f11 f11VarA5 = c11VarB1.a0("a[href*=/msfld/]");
                        xv1.e(f11VarA5, "select(...)");
                        c11Var6 = (c11) ic0.V(f11VarA5);
                        str14 = str23;
                        if (c11Var6 != null || (strH = c11Var6.h(str14)) == null) {
                            string2 = null;
                        } else {
                            string2 = c24.p0(strH).toString();
                        }
                        if (string2 == null && !c24.J(string2)) {
                            CB01Service cB01Service2 = service;
                            anonymousClass2.L$0 = str12;
                            anonymousClass2.L$1 = list;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.I$0 = i9;
                            anonymousClass2.label = 5;
                            Object page2 = cB01Service2.getPage(string2, anonymousClass2);
                            if (page2 != tk0Var) {
                                list2 = list;
                                episodesBySeason = page2;
                            }
                            return tk0Var;
                        }
                        str15 = str4;
                        str16 = str3;
                        f11VarA0 = c11VarB1.a0("p");
                        arrayListU = t00.u(f11VarA0, "select(...)");
                        size2 = f11VarA0.size();
                        i10 = 0;
                        while (i10 < size2) {
                            Object obj6 = f11VarA0.get(i10);
                            i10++;
                            String strM5 = t00.m((c11) obj6, "text(...)");
                            Matcher matcherY5 = t00.y("(\\d+)[x×](\\d+)", str16, strM5, "input", strM5);
                            xv1.e(matcherY5, str15);
                            b92VarA = b56.a(matcherY5, 0, strM5);
                            if (b92VarA != null || (str17 = (String) ic0.W(2, b92VarA.a())) == null || (numK2 = j24.k(str17)) == null) {
                                episode = null;
                            } else {
                                int iIntValue5 = numK2.intValue();
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                } while (((Episode) next).getNumber() != iIntValue5);
                                Episode episode4 = (Episode) next;
                                StringBuilder sb = new StringBuilder();
                                sb.append(str12);
                                str5 = str5;
                                sb.append(str5);
                                sb.append(i9);
                                sb.append("-e");
                                sb.append(iIntValue5);
                                episode = new Episode(sb.toString(), iIntValue5, episode4 != null ? episode4.getTitle() : null, null, episode4 != null ? episode4.getPoster() : null, episode4 != null ? episode4.getOverview() : null, null, null, 200, null);
                            }
                            if (episode != null) {
                                arrayListU.add(episode);
                            }
                            str5 = str5;
                        }
                        return arrayListU;
                    }
                    return j21Var;
                }
                if (i13 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i9 = anonymousClass2.I$0;
                list2 = (List) anonymousClass2.L$1;
                str12 = (String) anonymousClass2.L$0;
                o56.d(episodesBySeason);
                str3 = "compile(...)";
                str4 = "matcher(...)";
                str22 = "";
                str14 = str23;
            }
            f11 f11VarA6 = ((bx0) episodesBySeason).a0("table tr");
            xv1.c(f11VarA6);
            ArrayList arrayList = new ArrayList();
            int size3 = f11VarA6.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj7 = f11VarA6.get(i15);
                i15++;
                c11 c11VarB2 = ((c11) obj7).b0("td");
                String string3 = (c11VarB2 == null || (strD3 = c11VarB2.d0()) == null) ? null : c24.p0(strD3).toString();
                if (string3 == null) {
                    string3 = str22;
                }
                ni3 ni3Var = ni3.IGNORE_CASE;
                Pattern patternCompile2 = Pattern.compile("S(\\d{1,2})E", iY);
                String str26 = str3;
                xv1.e(patternCompile2, str26);
                Matcher matcher = patternCompile2.matcher(string3);
                String str27 = str4;
                xv1.e(matcher, str27);
                b92 b92VarA4 = b56.a(matcher, 0, string3);
                if (b92VarA4 == null) {
                    Pattern patternCompile3 = Pattern.compile("(?:^|\\b|\\.)(\\d{1,2})x\\d", iY);
                    xv1.e(patternCompile3, str26);
                    Matcher matcher2 = patternCompile3.matcher(string3);
                    xv1.e(matcher2, str27);
                    b92VarA4 = b56.a(matcher2, 0, string3);
                }
                Integer numK8 = (b92VarA4 == null || (str21 = (String) ic0.W(1, b92VarA4.a())) == null) ? null : j24.k(str21);
                if (numK8 != null) {
                    arrayList.add(numK8);
                }
                str3 = str26;
                str4 = str27;
            }
            String str28 = str4;
            String str29 = str3;
            boolean z = ic0.O(arrayList).size() > 1;
            ArrayList arrayList2 = new ArrayList();
            int size4 = f11VarA6.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 < size4) {
                Object obj8 = f11VarA6.get(i17);
                i17++;
                int i18 = i16 + 1;
                if (i16 < 0) {
                    jc0.A();
                    throw null;
                }
                c11 c11Var8 = (c11) obj8;
                c11 c11VarB3 = c11Var8.b0("td");
                String string4 = (c11VarB3 == null || (strD2 = c11VarB3.d0()) == null) ? null : c24.p0(strD2).toString();
                if (string4 == null) {
                    string4 = str22;
                }
                f11 f11Var2 = f11VarA6;
                c11 c11VarB4 = c11Var8.b0("a[href*=/msfi/]");
                if (c11VarB4 == null || (strH3 = c11VarB4.h(str14)) == null || (string = c24.p0(strH3).toString()) == null) {
                    c11 c11VarB5 = c11Var8.b0("a[href]");
                    if (c11VarB5 == null || (strH2 = c11VarB5.h(str14)) == null) {
                        i11 = size4;
                        list3 = list2;
                    } else {
                        String string5 = c24.p0(strH2).toString();
                        ni3 ni3Var2 = ni3.IGNORE_CASE;
                        Pattern patternCompile4 = Pattern.compile("S(\\d{1,2})E(\\d{1,3})", iY);
                        xv1.e(patternCompile4, str29);
                        Matcher matcher3 = patternCompile4.matcher(string4);
                        xv1.e(matcher3, str28);
                        i11 = size4;
                        b92VarA2 = b56.a(matcher3, 0, string4);
                        if (b92VarA2 == null) {
                            Pattern patternCompile5 = Pattern.compile("(?:^|\\b|\\.)(\\d{1,2})x(\\d{1,3})", iY);
                            xv1.e(patternCompile5, str29);
                            Matcher matcher4 = patternCompile5.matcher(string4);
                            xv1.e(matcher4, str28);
                            b92VarA2 = b56.a(matcher4, 0, string4);
                        }
                        if (b92VarA2 != null) {
                            list3 = list2;
                            Integer numK9 = j24.k((String) ((z82) b92VarA2.a()).get(1));
                            numK5 = j24.k((String) ((z82) b92VarA2.a()).get(2));
                            if (z || numK9 == null || numK9.intValue() == i9) {
                                if (numK5 != null) {
                                    iIntValue3 = numK5.intValue();
                                } else {
                                    iIntValue3 = i18;
                                }
                            }
                        } else {
                            list3 = list2;
                            Pattern patternCompile6 = Pattern.compile("(?:\\.|\\b|E)(\\d{1,4})(?:\\.|\\b|ITA|WEB|SUB)", iY);
                            xv1.e(patternCompile6, str29);
                            Matcher matcher5 = patternCompile6.matcher(string4);
                            xv1.e(matcher5, str28);
                            b92VarA3 = b56.a(matcher5, 0, string4);
                            if (b92VarA3 != null || (str19 = (String) ic0.W(1, b92VarA3.a())) == null || (numK4 = j24.k(str19)) == null) {
                                Pattern patternCompile7 = Pattern.compile("(\\d{1,4})");
                                xv1.e(patternCompile7, str29);
                                Matcher matcher6 = patternCompile7.matcher(string4);
                                xv1.e(matcher6, str28);
                                b92 b92VarA5 = b56.a(matcher6, 0, string4);
                                numK3 = (b92VarA5 != null || (str18 = (String) ic0.W(1, b92VarA5.a())) == null) ? null : j24.k(str18);
                                if (numK3 != null) {
                                    iIntValue3 = numK3.intValue();
                                } else {
                                    iIntValue3 = i18;
                                }
                            } else {
                                iIntValue3 = numK4.intValue();
                            }
                            it = list3.iterator();
                            do {
                                if (it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                            } while (((Episode) next2).getNumber() != iIntValue3);
                            episode3 = (Episode) next2;
                            String str30 = str12 + "#epUrl=" + string5;
                            if (episode3 != null || (title = episode3.getTitle()) == null) {
                                if (c24.J(string4)) {
                                    string4 = "Episodio " + iIntValue3;
                                }
                                str20 = string4;
                            } else {
                                str20 = title;
                            }
                            if (episode3 != null) {
                                poster = episode3.getPoster();
                            } else {
                                poster = null;
                            }
                            if (episode3 != null) {
                                overview = episode3.getOverview();
                            } else {
                                overview = null;
                            }
                            episode2 = new Episode(str30, iIntValue3, str20, null, poster, overview, null, null, 200, null);
                        }
                        it = list3.iterator();
                        do {
                            if (it.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it.next();
                        } while (((Episode) next2).getNumber() != iIntValue3);
                        episode3 = (Episode) next2;
                        String str31 = str12 + "#epUrl=" + string5;
                        if (episode3 != null) {
                            if (c24.J(string4)) {
                                string4 = "Episodio " + iIntValue3;
                            }
                            str20 = string4;
                        } else {
                            if (c24.J(string4)) {
                                string4 = "Episodio " + iIntValue3;
                            }
                            str20 = string4;
                        }
                        if (episode3 != null) {
                            poster = episode3.getPoster();
                        } else {
                            poster = null;
                        }
                        if (episode3 != null) {
                            overview = episode3.getOverview();
                        } else {
                            overview = null;
                        }
                        episode2 = new Episode(str31, iIntValue3, str20, null, poster, overview, null, null, 200, null);
                    }
                    episode2 = null;
                } else {
                    ni3 ni3Var3 = ni3.IGNORE_CASE;
                    Pattern patternCompile8 = Pattern.compile("S(\\d{1,2})E(\\d{1,3})", iY);
                    xv1.e(patternCompile8, str29);
                    Matcher matcher7 = patternCompile8.matcher(string4);
                    xv1.e(matcher7, str28);
                    i11 = size4;
                    b92VarA2 = b56.a(matcher7, 0, string4);
                    if (b92VarA2 == null) {
                        Pattern patternCompile9 = Pattern.compile("(?:^|\\b|\\.)(\\d{1,2})x(\\d{1,3})", iY);
                        xv1.e(patternCompile9, str29);
                        Matcher matcher8 = patternCompile9.matcher(string4);
                        xv1.e(matcher8, str28);
                        b92VarA2 = b56.a(matcher8, 0, string4);
                    }
                    if (b92VarA2 != null) {
                        list3 = list2;
                        Integer numK10 = j24.k((String) ((z82) b92VarA2.a()).get(1));
                        numK5 = j24.k((String) ((z82) b92VarA2.a()).get(2));
                        if (z) {
                        }
                        if (numK5 != null) {
                            iIntValue3 = numK5.intValue();
                        } else {
                            iIntValue3 = i18;
                        }
                    } else {
                        list3 = list2;
                        Pattern patternCompile10 = Pattern.compile("(?:\\.|\\b|E)(\\d{1,4})(?:\\.|\\b|ITA|WEB|SUB)", iY);
                        xv1.e(patternCompile10, str29);
                        Matcher matcher9 = patternCompile10.matcher(string4);
                        xv1.e(matcher9, str28);
                        b92VarA3 = b56.a(matcher9, 0, string4);
                        if (b92VarA3 != null) {
                        }
                        Pattern patternCompile11 = Pattern.compile("(\\d{1,4})");
                        xv1.e(patternCompile11, str29);
                        Matcher matcher10 = patternCompile11.matcher(string4);
                        xv1.e(matcher10, str28);
                        b92 b92VarA6 = b56.a(matcher10, 0, string4);
                        if (b92VarA6 != null) {
                        }
                        if (numK3 != null) {
                            iIntValue3 = numK3.intValue();
                        } else {
                            iIntValue3 = i18;
                        }
                        it = list3.iterator();
                        do {
                            if (it.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it.next();
                        } while (((Episode) next2).getNumber() != iIntValue3);
                        episode3 = (Episode) next2;
                        String str32 = str12 + "#epUrl=" + string5;
                        if (episode3 != null) {
                            if (c24.J(string4)) {
                                string4 = "Episodio " + iIntValue3;
                            }
                            str20 = string4;
                        } else {
                            if (c24.J(string4)) {
                                string4 = "Episodio " + iIntValue3;
                            }
                            str20 = string4;
                        }
                        if (episode3 != null) {
                            poster = episode3.getPoster();
                        } else {
                            poster = null;
                        }
                        if (episode3 != null) {
                            overview = episode3.getOverview();
                        } else {
                            overview = null;
                        }
                        episode2 = new Episode(str32, iIntValue3, str20, null, poster, overview, null, null, 200, null);
                    }
                    it = list3.iterator();
                    do {
                        if (it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (((Episode) next2).getNumber() != iIntValue3);
                    episode3 = (Episode) next2;
                    String str33 = str12 + "#epUrl=" + string5;
                    if (episode3 != null) {
                        if (c24.J(string4)) {
                            string4 = "Episodio " + iIntValue3;
                        }
                        str20 = string4;
                    } else {
                        if (c24.J(string4)) {
                            string4 = "Episodio " + iIntValue3;
                        }
                        str20 = string4;
                    }
                    if (episode3 != null) {
                        poster = episode3.getPoster();
                    } else {
                        poster = null;
                    }
                    if (episode3 != null) {
                        overview = episode3.getOverview();
                    } else {
                        overview = null;
                    }
                    episode2 = new Episode(str33, iIntValue3, str20, null, poster, overview, null, null, 200, null);
                }
                if (episode2 != null) {
                    arrayList2.add(episode2);
                }
                f11VarA6 = f11Var2;
                size4 = i11;
                i16 = i18;
                list2 = list3;
            }
            return arrayList2;
            bx0 bx0Var = (bx0) episodesBySeason;
            c11 c11VarB6 = bx0Var.b0("h1");
            String strD4 = c11VarB6 != null ? c11VarB6.d0() : null;
            if (strD4 == null) {
                strD4 = "";
            }
            String strCleanTitle = cB01Provider.cleanTitle(strD4);
            f11 f11VarA7 = bx0Var.a0("div.sp-wrap");
            if (num != null) {
                xv1.c(f11VarA7);
                mv1 mv1VarT = jc0.t(f11VarA7);
                Integer num3 = num;
                int iIntValue6 = num3.intValue();
                if (iIntValue6 < 0 || iIntValue6 > mv1VarT.S) {
                    xv1.c(f11VarA7);
                    size = f11VarA7.size();
                    i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            f11Var = f11VarA7;
                            obj = null;
                            break;
                        }
                        obj = f11VarA7.get(i2);
                        i3 = i2 + 1;
                        i4 = size;
                        c11VarB0 = ((c11) obj).b0("div.sp-head");
                        if (c11VarB0 != null || (strD0 = c11VarB0.d0()) == null) {
                            string = null;
                        } else {
                            string = c24.p0(strD0).toString();
                        }
                        if (string == null) {
                            string = "";
                        }
                        f11Var = f11VarA7;
                        String strL = cd2.l(i, "STAGIONE\\s+");
                        ni3 ni3Var4 = ni3.IGNORE_CASE;
                        xv1.f(strL, "pattern");
                        patternCompile = Pattern.compile(strL, iY);
                        xv1.e(patternCompile, "compile(...)");
                        if (patternCompile.matcher(string).find()) {
                            break;
                        }
                        size = i4;
                        f11VarA7 = f11Var;
                        i2 = i3;
                    }
                    c11Var = (c11) obj;
                    if (c11Var == null) {
                        c11Var2 = (c11) ic0.V(f11Var);
                    } else {
                        c11Var2 = c11Var;
                    }
                } else {
                    c11Var2 = (c11) f11VarA7.get(num3.intValue());
                }
            } else {
                xv1.c(f11VarA7);
                size = f11VarA7.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        f11Var = f11VarA7;
                        obj = null;
                        break;
                    }
                    obj = f11VarA7.get(i2);
                    i3 = i2 + 1;
                    i4 = size;
                    c11VarB0 = ((c11) obj).b0("div.sp-head");
                    if (c11VarB0 != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    f11Var = f11VarA7;
                    String strL2 = cd2.l(i, "STAGIONE\\s+");
                    ni3 ni3Var5 = ni3.IGNORE_CASE;
                    xv1.f(strL2, "pattern");
                    patternCompile = Pattern.compile(strL2, iY);
                    xv1.e(patternCompile, "compile(...)");
                    if (patternCompile.matcher(string).find()) {
                        break;
                        break;
                    }
                    size = i4;
                    f11VarA7 = f11Var;
                    i2 = i3;
                }
                c11Var = (c11) obj;
                if (c11Var == null) {
                    c11Var2 = (c11) ic0.V(f11Var);
                } else {
                    c11Var2 = c11Var;
                }
            }
            if (c11Var2 != null) {
                c11 c11VarB7 = c11Var2.b0("div.sp-head");
                String string6 = (c11VarB7 == null || (strD1 = c11VarB7.d0()) == null) ? null : c24.p0(strD1).toString();
                if (string6 == null) {
                    string6 = "";
                }
                ni3 ni3Var6 = ni3.IGNORE_CASE;
                Pattern patternCompile12 = Pattern.compile("STAGIONE\\s+(\\d+)", iY);
                xv1.e(patternCompile12, "compile(...)");
                Matcher matcher11 = patternCompile12.matcher(string6);
                xv1.e(matcher11, "matcher(...)");
                b92 b92VarA7 = b56.a(matcher11, 0, string6);
                iIntValue = (b92VarA7 == null || (str9 = (String) ic0.W(1, b92VarA7.a())) == null || (numK = j24.k(str9)) == null) ? i : numK.intValue();
                Pattern patternCompile13 = Pattern.compile("\\s*-\\s*(?:ITA|SUB ITA|HD|HD/3D)\\s*$", iY);
                xv1.e(patternCompile13, "compile(...)");
                String strReplaceAll = patternCompile13.matcher(string6).replaceAll("");
                xv1.e(strReplaceAll, "replaceAll(...)");
                Pattern patternCompile14 = Pattern.compile("STAGIONE\\s+\\d+", iY);
                xv1.e(patternCompile14, "compile(...)");
                String strReplaceAll2 = patternCompile14.matcher(strReplaceAll).replaceAll("");
                xv1.e(strReplaceAll2, "replaceAll(...)");
                Pattern patternCompile15 = Pattern.compile("COMPLETA", iY);
                xv1.e(patternCompile15, "compile(...)");
                String strReplaceAll3 = patternCompile15.matcher(strReplaceAll2).replaceAll("");
                xv1.e(strReplaceAll3, "replaceAll(...)");
                String string7 = c24.p0(strReplaceAll3).toString();
                String strF = (c24.J(string7) || string7.equalsIgnoreCase("SERIE") || string7.equalsIgnoreCase("TUTTE LE STAGIONI")) ? null : sc0.f(strCleanTitle, " ", string7);
                if (strF != null) {
                    TmdbUtils tmdbUtils4 = TmdbUtils.INSTANCE;
                    String language5 = INSTANCE.getLanguage();
                    anonymousClass2.L$0 = cB01Provider;
                    anonymousClass2.L$1 = str2;
                    anonymousClass2.L$2 = strCleanTitle;
                    anonymousClass2.L$3 = c11Var2;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.I$1 = iIntValue;
                    c11 c11Var9 = c11Var2;
                    anonymousClass2.label = 2;
                    str3 = "compile(...)";
                    str5 = "#s";
                    str4 = "matcher(...)";
                    i5 = 3;
                    tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils4, strF, null, language5, anonymousClass2, 2, null);
                    if (tvShow$default != tk0Var) {
                        int i19 = iIntValue;
                        i6 = i;
                        i7 = i19;
                        cB01Provider3 = cB01Provider;
                        str8 = strCleanTitle;
                        c11Var3 = c11Var9;
                        int i110 = i6;
                        iIntValue = i7;
                        i = i110;
                        String str210 = str8;
                        tvShow = (TvShow) tvShow$default;
                        str7 = str2;
                        cB01Provider2 = cB01Provider3;
                        str6 = str210;
                        TmdbUtils tmdbUtils5 = TmdbUtils.INSTANCE;
                        String language6 = cB01Provider2.getLanguage();
                        anonymousClass2.L$0 = cB01Provider2;
                        anonymousClass2.L$1 = str7;
                        anonymousClass2.L$2 = c11Var3;
                        anonymousClass2.L$3 = tvShow;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.I$1 = iIntValue;
                        anonymousClass2.label = i5;
                        str10 = str7;
                        tvShow$default2 = TmdbUtils.getTvShow$default(tmdbUtils5, str6, null, language6, anonymousClass2, 2, null);
                        if (tvShow$default2 != tk0Var) {
                            i8 = i;
                            iIntValue2 = iIntValue;
                            str11 = str10;
                            episodesBySeason = tvShow$default2;
                            tvShow2 = tvShow;
                            cB01Provider4 = cB01Provider2;
                            c11Var4 = c11Var3;
                            tvShow3 = (TvShow) episodesBySeason;
                            if (tvShow2 != null) {
                                tvShow3 = tvShow2;
                            }
                            if (tvShow2 == null) {
                                num2 = new Integer(iIntValue2);
                                if (num2.intValue() <= 0) {
                                    num2 = null;
                                }
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                } else {
                                    iIntValue2 = i8;
                                }
                            }
                            if (tvShow3 != null) {
                                TmdbUtils tmdbUtils6 = TmdbUtils.INSTANCE;
                                String id3 = tvShow3.getId();
                                String language7 = cB01Provider4.getLanguage();
                                anonymousClass2.L$0 = str11;
                                anonymousClass2.L$1 = c11Var4;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.I$0 = i8;
                                anonymousClass2.label = 4;
                                episodesBySeason = tmdbUtils6.getEpisodesBySeason(id3, iIntValue2, language7, anonymousClass2);
                                if (episodesBySeason != tk0Var) {
                                    str13 = str11;
                                    i9 = i8;
                                    c11Var5 = c11Var4;
                                    list = (List) episodesBySeason;
                                    c11Var4 = c11Var5;
                                    str12 = str13;
                                    c11VarB1 = c11Var4.b0("div.sp-body");
                                    if (c11VarB1 != null) {
                                        f11 f11VarA8 = c11VarB1.a0("a[href*=/msfld/]");
                                        xv1.e(f11VarA8, "select(...)");
                                        c11Var6 = (c11) ic0.V(f11VarA8);
                                        str14 = str23;
                                        if (c11Var6 != null) {
                                            string2 = null;
                                        } else {
                                            string2 = null;
                                        }
                                        if (string2 == null) {
                                        }
                                        str15 = str4;
                                        str16 = str3;
                                        f11VarA0 = c11VarB1.a0("p");
                                        arrayListU = t00.u(f11VarA0, "select(...)");
                                        size2 = f11VarA0.size();
                                        i10 = 0;
                                        while (i10 < size2) {
                                            Object obj9 = f11VarA0.get(i10);
                                            i10++;
                                            String strM6 = t00.m((c11) obj9, "text(...)");
                                            Matcher matcherY6 = t00.y("(\\d+)[x×](\\d+)", str16, strM6, "input", strM6);
                                            xv1.e(matcherY6, str15);
                                            b92VarA = b56.a(matcherY6, 0, strM6);
                                            if (b92VarA != null) {
                                            }
                                            episode = null;
                                            if (episode != null) {
                                                arrayListU.add(episode);
                                            }
                                            str5 = str5;
                                        }
                                        return arrayListU;
                                    }
                                }
                            } else {
                                i9 = i8;
                                list = j21Var;
                                str12 = str11;
                                c11VarB1 = c11Var4.b0("div.sp-body");
                                if (c11VarB1 != null) {
                                    f11 f11VarA9 = c11VarB1.a0("a[href*=/msfld/]");
                                    xv1.e(f11VarA9, "select(...)");
                                    c11Var6 = (c11) ic0.V(f11VarA9);
                                    str14 = str23;
                                    if (c11Var6 != null) {
                                        string2 = null;
                                    } else {
                                        string2 = null;
                                    }
                                    if (string2 == null) {
                                    }
                                    str15 = str4;
                                    str16 = str3;
                                    f11VarA0 = c11VarB1.a0("p");
                                    arrayListU = t00.u(f11VarA0, "select(...)");
                                    size2 = f11VarA0.size();
                                    i10 = 0;
                                    while (i10 < size2) {
                                        Object obj10 = f11VarA0.get(i10);
                                        i10++;
                                        String strM7 = t00.m((c11) obj10, "text(...)");
                                        Matcher matcherY7 = t00.y("(\\d+)[x×](\\d+)", str16, strM7, "input", strM7);
                                        xv1.e(matcherY7, str15);
                                        b92VarA = b56.a(matcherY7, 0, strM7);
                                        if (b92VarA != null) {
                                        }
                                        episode = null;
                                        if (episode != null) {
                                            arrayListU.add(episode);
                                        }
                                        str5 = str5;
                                    }
                                    return arrayListU;
                                }
                            }
                        }
                    }
                } else {
                    str23 = str23;
                    str3 = "compile(...)";
                    str4 = "matcher(...)";
                    str22 = "";
                    str5 = "#s";
                    i5 = 3;
                    str6 = strCleanTitle;
                    str7 = str2;
                    c11Var3 = c11Var2;
                    cB01Provider2 = cB01Provider;
                    tvShow = null;
                    TmdbUtils tmdbUtils7 = TmdbUtils.INSTANCE;
                    String language8 = cB01Provider2.getLanguage();
                    anonymousClass2.L$0 = cB01Provider2;
                    anonymousClass2.L$1 = str7;
                    anonymousClass2.L$2 = c11Var3;
                    anonymousClass2.L$3 = tvShow;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.I$1 = iIntValue;
                    anonymousClass2.label = i5;
                    str10 = str7;
                    tvShow$default2 = TmdbUtils.getTvShow$default(tmdbUtils7, str6, null, language8, anonymousClass2, 2, null);
                    if (tvShow$default2 != tk0Var) {
                        i8 = i;
                        iIntValue2 = iIntValue;
                        str11 = str10;
                        episodesBySeason = tvShow$default2;
                        tvShow2 = tvShow;
                        cB01Provider4 = cB01Provider2;
                        c11Var4 = c11Var3;
                        tvShow3 = (TvShow) episodesBySeason;
                        if (tvShow2 != null) {
                            tvShow3 = tvShow2;
                        }
                        if (tvShow2 == null) {
                            num2 = new Integer(iIntValue2);
                            if (num2.intValue() <= 0) {
                                num2 = null;
                            }
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = i8;
                            }
                        }
                        if (tvShow3 != null) {
                            TmdbUtils tmdbUtils8 = TmdbUtils.INSTANCE;
                            String id4 = tvShow3.getId();
                            String language9 = cB01Provider4.getLanguage();
                            anonymousClass2.L$0 = str11;
                            anonymousClass2.L$1 = c11Var4;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.I$0 = i8;
                            anonymousClass2.label = 4;
                            episodesBySeason = tmdbUtils8.getEpisodesBySeason(id4, iIntValue2, language9, anonymousClass2);
                            if (episodesBySeason != tk0Var) {
                                str13 = str11;
                                i9 = i8;
                                c11Var5 = c11Var4;
                                list = (List) episodesBySeason;
                                c11Var4 = c11Var5;
                                str12 = str13;
                                c11VarB1 = c11Var4.b0("div.sp-body");
                                if (c11VarB1 != null) {
                                    f11 f11VarA10 = c11VarB1.a0("a[href*=/msfld/]");
                                    xv1.e(f11VarA10, "select(...)");
                                    c11Var6 = (c11) ic0.V(f11VarA10);
                                    str14 = str23;
                                    if (c11Var6 != null) {
                                        string2 = null;
                                    } else {
                                        string2 = null;
                                    }
                                    if (string2 == null) {
                                    }
                                    str15 = str4;
                                    str16 = str3;
                                    f11VarA0 = c11VarB1.a0("p");
                                    arrayListU = t00.u(f11VarA0, "select(...)");
                                    size2 = f11VarA0.size();
                                    i10 = 0;
                                    while (i10 < size2) {
                                        Object obj11 = f11VarA0.get(i10);
                                        i10++;
                                        String strM8 = t00.m((c11) obj11, "text(...)");
                                        Matcher matcherY8 = t00.y("(\\d+)[x×](\\d+)", str16, strM8, "input", strM8);
                                        xv1.e(matcherY8, str15);
                                        b92VarA = b56.a(matcherY8, 0, strM8);
                                        if (b92VarA != null) {
                                        }
                                        episode = null;
                                        if (episode != null) {
                                            arrayListU.add(episode);
                                        }
                                        str5 = str5;
                                    }
                                    return arrayListU;
                                }
                            }
                        } else {
                            i9 = i8;
                            list = j21Var;
                            str12 = str11;
                            c11VarB1 = c11Var4.b0("div.sp-body");
                            if (c11VarB1 != null) {
                                f11 f11VarA11 = c11VarB1.a0("a[href*=/msfld/]");
                                xv1.e(f11VarA11, "select(...)");
                                c11Var6 = (c11) ic0.V(f11VarA11);
                                str14 = str23;
                                if (c11Var6 != null) {
                                    string2 = null;
                                } else {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                }
                                str15 = str4;
                                str16 = str3;
                                f11VarA0 = c11VarB1.a0("p");
                                arrayListU = t00.u(f11VarA0, "select(...)");
                                size2 = f11VarA0.size();
                                i10 = 0;
                                while (i10 < size2) {
                                    Object obj12 = f11VarA0.get(i10);
                                    i10++;
                                    String strM9 = t00.m((c11) obj12, "text(...)");
                                    Matcher matcherY9 = t00.y("(\\d+)[x×](\\d+)", str16, strM9, "input", strM9);
                                    xv1.e(matcherY9, str15);
                                    b92VarA = b56.a(matcherY9, 0, strM9);
                                    if (b92VarA != null) {
                                    }
                                    episode = null;
                                    if (episode != null) {
                                        arrayListU.add(episode);
                                    }
                                    str5 = str5;
                                }
                                return arrayListU;
                            }
                        }
                    }
                }
                return tk0Var;
            }
        } catch (Exception unused) {
        }
        return j21Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C01071 c01071;
        String str2;
        if (qj0Var instanceof C01071) {
            c01071 = (C01071) qj0Var;
            int i2 = c01071.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01071.label = i2 - Integer.MIN_VALUE;
            } else {
                c01071 = new C01071(qj0Var);
            }
        } else {
            c01071 = new C01071(qj0Var);
        }
        Object page = c01071.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01071.label;
        int i4 = 0;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (i <= 1) {
                    str2 = str;
                } else {
                    str2 = c24.s0(str, '/') + "/page/" + i + "/";
                }
                CB01Service cB01Service = service;
                c01071.L$0 = str;
                c01071.label = 1;
                page = cB01Service.getPage(str2, c01071);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c01071.L$0;
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("div.card.mp-post.horizontal");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                CB01Provider cB01Provider = INSTANCE;
                xv1.c(c11Var);
                Movie homeMovie = cB01Provider.parseHomeMovie(c11Var);
                if (homeMovie != null) {
                    arrayList.add(homeMovie);
                }
            }
            String upperCase = k24.r(c24.g0(str, '/'), '-', ' ').toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            return new Genre(str, upperCase, arrayList);
        } catch (Exception unused) {
            return new Genre(str, c24.g0(str, '/'), j21.R);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01081 c01081;
        if (qj0Var instanceof C01081) {
            c01081 = (C01081) qj0Var;
            int i = c01081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01081.label = i - Integer.MIN_VALUE;
            } else {
                c01081 = new C01081(qj0Var);
            }
        } else {
            c01081 = new C01081(qj0Var);
        }
        Object home = c01081.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01081.label;
        if (i2 == 0) {
            o56.d(home);
            CB01Service cB01Service = service;
            c01081.label = 1;
            home = cB01Service.getHome(c01081);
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
        f11 f11VarA0 = bx0Var.a0("div.card.mp-post.horizontal");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            CB01Provider cB01Provider = INSTANCE;
            xv1.c(c11Var);
            Movie homeMovie = cB01Provider.parseHomeMovie(c11Var);
            if (homeMovie != null) {
                arrayListU.add(homeMovie);
            }
        }
        if (!arrayListU.isEmpty()) {
            arrayList.add(new Category("Film", arrayListU));
        }
        f11 f11VarA1 = bx0Var.a0("#rpwe_widget-2 ul.rpwe-ul li.rpwe-li");
        ArrayList arrayListU2 = t00.u(f11VarA1, "select(...)");
        int size2 = f11VarA1.size();
        while (i3 < size2) {
            Object obj2 = f11VarA1.get(i3);
            i3++;
            c11 c11Var2 = (c11) obj2;
            CB01Provider cB01Provider2 = INSTANCE;
            xv1.c(c11Var2);
            Movie latestMovie = cB01Provider2.parseLatestMovie(c11Var2);
            if (latestMovie != null) {
                arrayListU2.add(latestMovie);
            }
        }
        if (!arrayListU2.isEmpty()) {
            arrayList.add(new Category("Ultimi Film Aggiunti", arrayListU2));
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(getBaseUrl(), "/apple-icon-180x180px.png");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0212  */
    /* JADX WARN: Code duplicated, block: B:104:0x021a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0236  */
    /* JADX WARN: Code duplicated, block: B:114:0x0242  */
    /* JADX WARN: Code duplicated, block: B:116:0x0248  */
    /* JADX WARN: Code duplicated, block: B:120:0x0252  */
    /* JADX WARN: Code duplicated, block: B:122:0x025a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0273  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:149:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:156:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0146  */
    /* JADX WARN: Code duplicated, block: B:57:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    /* JADX WARN: Code duplicated, block: B:72:0x018e  */
    /* JADX WARN: Code duplicated, block: B:78:0x01af  */
    /* JADX WARN: Code duplicated, block: B:84:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0208  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01091 c01091;
        CB01Provider cB01Provider;
        String string;
        String strD0;
        boolean z;
        Integer numK;
        Integer num;
        String str2;
        ?? r0;
        Object movie$default;
        String str3;
        bx0 bx0Var;
        String str4;
        String str5;
        String str6;
        Integer num2;
        String strD1;
        String str7;
        String strD2;
        Movie movie;
        c11 c11VarB0;
        String str8;
        f11 f11VarA0;
        int size;
        int i;
        Object obj;
        c11 c11Var;
        String str9;
        String strD3;
        String strD4;
        j21 j21Var;
        c11 c11VarB1;
        String strD5;
        String string2;
        List<Genre> genresText;
        c11 c11VarB2;
        String str10;
        String strH;
        String str11;
        c11 c11VarB3;
        Double d;
        String strD6;
        String string3;
        String str12;
        Integer num3;
        String banner;
        List<People> list;
        List<People> cast;
        Integer runtime;
        Calendar released;
        String str13 = str;
        int iY = hl0.y(2);
        if (qj0Var instanceof C01091) {
            c01091 = (C01091) qj0Var;
            int i2 = c01091.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01091.label = i2 - Integer.MIN_VALUE;
            } else {
                c01091 = new C01091(qj0Var);
            }
        } else {
            c01091 = new C01091(qj0Var);
        }
        C01091 c01092 = c01091;
        Object page = c01092.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01092.label;
        if (i3 == 0) {
            o56.d(page);
            CB01Service cB01Service = service;
            c01092.L$0 = this;
            c01092.L$1 = str13;
            c01092.label = 1;
            page = cB01Service.getPage(str13, c01092);
            if (page != tk0Var) {
                cB01Provider = this;
            }
            return tk0Var;
        }
        if (i3 == 1) {
            str13 = (String) c01092.L$1;
            cB01Provider = (CB01Provider) c01092.L$0;
            o56.d(page);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num2 = (Integer) c01092.L$5;
            str4 = (String) c01092.L$4;
            String str14 = (String) c01092.L$3;
            str6 = (String) c01092.L$2;
            bx0Var = (bx0) c01092.L$1;
            String str15 = (String) c01092.L$0;
            o56.d(page);
            str5 = str14;
            r0 = 1;
            str3 = str15;
        }
        movie = (Movie) page;
        if (movie != null || (strH = movie.getPoster()) == null) {
            c11VarB0 = bx0Var.b0("div.sequex-featured-img.s-post img[src]");
            if (c11VarB0 != null) {
                String strH2 = c11VarB0.h("src");
                str8 = strH2;
            } else {
                str8 = null;
            }
        } else {
            str8 = strH2;
        }
        if (movie != null || (string = movie.getOverview()) == null) {
            f11VarA0 = bx0Var.a0("div.ignore-css > p");
            xv1.e(f11VarA0, "select(...)");
            size = f11VarA0.size();
            i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA0.get(i);
                i++;
                strD4 = ((c11) obj).d0();
                xv1.e(strD4, "text(...)");
            } while (c24.w(strD4, "DURATA", r0));
            c11Var = (c11) obj;
            if (c11Var != null || (strD3 = c11Var.d0()) == null) {
                str9 = null;
            } else {
                ni3 ni3Var = ni3.IGNORE_CASE;
                Pattern patternCompile = Pattern.compile("\\s*\\+?Info\\s*»\\s*$", iY);
                xv1.e(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(strD3).replaceAll("");
                xv1.e(strReplaceAll, "replaceAll(...)");
                String string4 = c24.p0(strReplaceAll).toString();
                str9 = string4;
            }
        } else {
            str9 = string4;
        }
        j21Var = j21.R;
        List<Genre> list2 = ((movie != null || (genresText = movie.getGenres()) == null) && ((c11VarB1 = bx0Var.b0("div.ignore-css > p > strong")) == null || (strD5 = c11VarB1.d0()) == null || (string2 = c24.p0(strD5).toString()) == null || (genresText = INSTANCE.parseGenresText(string2, r0)) == null)) ? j21Var : genresText;
        if (movie != null || (strQ = movie.getTrailer()) == null) {
            c11VarB2 = bx0Var.b0("table.cbtable:has(font:matchesOwn(^Guarda il Trailer:$)) + p iframe[data-src*='youtube.com/embed/']");
            if (c11VarB2 != null || (strH = c11VarB2.h("data-src")) == null) {
                str10 = null;
            } else {
                String strQ = k24.q(strH, "/embed/", "/watch?v=", false);
                str10 = strQ;
            }
        } else {
            str10 = strQ;
        }
        if (!c24.w(str6, "[HD]", r0) || c24.w(str6, "[HD/3D]", r0)) {
            str11 = "HD";
        } else {
            str11 = null;
        }
        if (movie != null || (dG = movie.getRating()) == null) {
            c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
            if (c11VarB3 != null || (strD6 = c11VarB3.d0()) == null || (string3 = c24.p0(strD6).toString()) == null) {
                d = null;
            } else {
                Double dG = i24.g(string3);
                d = dG;
            }
        } else {
            d = dG;
        }
        if (movie != null || (released = movie.getReleased()) == 0) {
            str12 = str4;
        } else {
            String str16 = released.get(r0) + "-" + (released.get(2) + r0) + "-" + released.get(5);
            if (str16 == null) {
                str12 = str4;
            } else {
                str12 = str16;
            }
        }
        if (movie != null || (runtime = movie.getRuntime()) == null) {
            num3 = num2;
        } else {
            num3 = runtime;
        }
        if (movie != null) {
            banner = movie.getBanner();
        } else {
            banner = null;
        }
        String imdbId = movie != null ? movie.getImdbId() : null;
        if (movie != null || (cast = movie.getCast()) == null) {
            list = j21Var;
        } else {
            list = cast;
        }
        return new Movie(str3, str5, str9, str12, num3, str10, str11, d, str8, banner, imdbId, null, list2, null, list, null, false, 108544, null);
        bx0 bx0Var2 = (bx0) page;
        c11 c11VarB4 = bx0Var2.b0("span.breadcrumb_last");
        if (c11VarB4 == null || (strD2 = c11VarB4.d0()) == null || (string = c24.p0(strD2).toString()) == null) {
            c11 c11VarB5 = bx0Var2.b0("h1, h2");
            string = (c11VarB5 == null || (strD0 = c11VarB5.d0()) == null) ? "" : c24.p0(strD0).toString();
        }
        String strCleanTitle = cB01Provider.cleanTitle(string);
        Matcher matcherY = t00.y("\\((\\d{4})\\)", "compile(...)", string, "input", string);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, string);
        String str17 = b92VarA != null ? (String) ic0.W(1, b92VarA.a()) : null;
        c11 c11VarB6 = bx0Var2.b0("div.ignore-css > p > strong");
        if (c11VarB6 != null && (strD1 = c11VarB6.d0()) != null) {
            ni3 ni3Var2 = ni3.IGNORE_CASE;
            Pattern patternCompile2 = Pattern.compile("DURATA\\s+(\\d+)", iY);
            xv1.e(patternCompile2, "compile(...)");
            Matcher matcher = patternCompile2.matcher(strD1);
            xv1.e(matcher, "matcher(...)");
            z = false;
            b92 b92VarA2 = b56.a(matcher, 0, strD1);
            if (b92VarA2 != null && (str7 = (String) ic0.W(1, b92VarA2.a())) != null) {
                numK = j24.k(str7);
            }
            CB01Provider cB01Provider2 = cB01Provider;
            TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
            String language2 = cB01Provider2.getLanguage();
            c01092.L$0 = str13;
            c01092.L$1 = bx0Var2;
            c01092.L$2 = string;
            c01092.L$3 = strCleanTitle;
            c01092.L$4 = str17;
            c01092.L$5 = numK;
            c01092.label = 2;
            num = numK;
            str2 = string;
            r0 = 1;
            movie$default = TmdbUtils.getMovie$default(tmdbUtils, strCleanTitle, null, language2, c01092, 2, null);
            if (movie$default != tk0Var) {
                str3 = str13;
                bx0Var = bx0Var2;
                str4 = str17;
                page = movie$default;
                str5 = strCleanTitle;
                str6 = str2;
                num2 = num;
                movie = (Movie) page;
                if (movie != null) {
                    c11VarB0 = bx0Var.b0("div.sequex-featured-img.s-post img[src]");
                    if (c11VarB0 != null) {
                        String strH3 = c11VarB0.h("src");
                        str8 = strH3;
                    } else {
                        str8 = null;
                    }
                } else {
                    c11VarB0 = bx0Var.b0("div.sequex-featured-img.s-post img[src]");
                    if (c11VarB0 != null) {
                        String strH4 = c11VarB0.h("src");
                        str8 = strH4;
                    } else {
                        str8 = null;
                    }
                }
                if (movie != null) {
                    f11VarA0 = bx0Var.a0("div.ignore-css > p");
                    xv1.e(f11VarA0, "select(...)");
                    size = f11VarA0.size();
                    i = 0;
                    do {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = f11VarA0.get(i);
                        i++;
                        strD4 = ((c11) obj).d0();
                        xv1.e(strD4, "text(...)");
                    } while (c24.w(strD4, "DURATA", r0));
                    c11Var = (c11) obj;
                    if (c11Var != null) {
                    }
                    str9 = null;
                } else {
                    f11VarA0 = bx0Var.a0("div.ignore-css > p");
                    xv1.e(f11VarA0, "select(...)");
                    size = f11VarA0.size();
                    i = 0;
                    do {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = f11VarA0.get(i);
                        i++;
                        strD4 = ((c11) obj).d0();
                        xv1.e(strD4, "text(...)");
                    } while (c24.w(strD4, "DURATA", r0));
                    c11Var = (c11) obj;
                    if (c11Var != null) {
                    }
                    str9 = null;
                }
                j21Var = j21.R;
                if (movie != null) {
                }
                if (movie != null) {
                    c11VarB2 = bx0Var.b0("table.cbtable:has(font:matchesOwn(^Guarda il Trailer:$)) + p iframe[data-src*='youtube.com/embed/']");
                    if (c11VarB2 != null) {
                    }
                    str10 = null;
                } else {
                    c11VarB2 = bx0Var.b0("table.cbtable:has(font:matchesOwn(^Guarda il Trailer:$)) + p iframe[data-src*='youtube.com/embed/']");
                    if (c11VarB2 != null) {
                    }
                    str10 = null;
                }
                if (c24.w(str6, "[HD]", r0)) {
                    str11 = "HD";
                } else {
                    str11 = "HD";
                }
                if (movie != null) {
                    c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                    if (c11VarB3 != null) {
                    }
                    d = null;
                } else {
                    c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                    if (c11VarB3 != null) {
                    }
                    d = null;
                }
                if (movie != null) {
                    str12 = str4;
                } else {
                    str12 = str4;
                }
                if (movie != null) {
                    num3 = num2;
                } else {
                    num3 = num2;
                }
                if (movie != null) {
                    banner = movie.getBanner();
                } else {
                    banner = null;
                }
                String imdbId2 = movie != null ? movie.getImdbId() : null;
                if (movie != null) {
                    list = j21Var;
                } else {
                    list = j21Var;
                }
                return new Movie(str3, str5, str9, str12, num3, str10, str11, d, str8, banner, imdbId2, null, list2, null, list, null, false, 108544, null);
            }
            return tk0Var;
        }
        z = false;
        numK = null;
        CB01Provider cB01Provider3 = cB01Provider;
        TmdbUtils tmdbUtils2 = TmdbUtils.INSTANCE;
        String language3 = cB01Provider3.getLanguage();
        c01092.L$0 = str13;
        c01092.L$1 = bx0Var2;
        c01092.L$2 = string;
        c01092.L$3 = strCleanTitle;
        c01092.L$4 = str17;
        c01092.L$5 = numK;
        c01092.label = 2;
        num = numK;
        str2 = string;
        r0 = 1;
        movie$default = TmdbUtils.getMovie$default(tmdbUtils2, strCleanTitle, null, language3, c01092, 2, null);
        if (movie$default != tk0Var) {
            str3 = str13;
            bx0Var = bx0Var2;
            str4 = str17;
            page = movie$default;
            str5 = strCleanTitle;
            str6 = str2;
            num2 = num;
            movie = (Movie) page;
            if (movie != null) {
                c11VarB0 = bx0Var.b0("div.sequex-featured-img.s-post img[src]");
                if (c11VarB0 != null) {
                    String strH5 = c11VarB0.h("src");
                    str8 = strH5;
                } else {
                    str8 = null;
                }
            } else {
                c11VarB0 = bx0Var.b0("div.sequex-featured-img.s-post img[src]");
                if (c11VarB0 != null) {
                    String strH6 = c11VarB0.h("src");
                    str8 = strH6;
                } else {
                    str8 = null;
                }
            }
            if (movie != null) {
                f11VarA0 = bx0Var.a0("div.ignore-css > p");
                xv1.e(f11VarA0, "select(...)");
                size = f11VarA0.size();
                i = 0;
                do {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = f11VarA0.get(i);
                    i++;
                    strD4 = ((c11) obj).d0();
                    xv1.e(strD4, "text(...)");
                } while (c24.w(strD4, "DURATA", r0));
                c11Var = (c11) obj;
                if (c11Var != null) {
                }
                str9 = null;
            } else {
                f11VarA0 = bx0Var.a0("div.ignore-css > p");
                xv1.e(f11VarA0, "select(...)");
                size = f11VarA0.size();
                i = 0;
                do {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = f11VarA0.get(i);
                    i++;
                    strD4 = ((c11) obj).d0();
                    xv1.e(strD4, "text(...)");
                } while (c24.w(strD4, "DURATA", r0));
                c11Var = (c11) obj;
                if (c11Var != null) {
                }
                str9 = null;
            }
            j21Var = j21.R;
            if (movie != null) {
            }
            if (movie != null) {
                c11VarB2 = bx0Var.b0("table.cbtable:has(font:matchesOwn(^Guarda il Trailer:$)) + p iframe[data-src*='youtube.com/embed/']");
                if (c11VarB2 != null) {
                }
                str10 = null;
            } else {
                c11VarB2 = bx0Var.b0("table.cbtable:has(font:matchesOwn(^Guarda il Trailer:$)) + p iframe[data-src*='youtube.com/embed/']");
                if (c11VarB2 != null) {
                }
                str10 = null;
            }
            if (c24.w(str6, "[HD]", r0)) {
                str11 = "HD";
            } else {
                str11 = "HD";
            }
            if (movie != null) {
                c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                if (c11VarB3 != null) {
                }
                d = null;
            } else {
                c11VarB3 = bx0Var.b0("div.imdb_r [itemprop=ratingValue]");
                if (c11VarB3 != null) {
                }
                d = null;
            }
            if (movie != null) {
                str12 = str4;
            } else {
                str12 = str4;
            }
            if (movie != null) {
                num3 = num2;
            } else {
                num3 = num2;
            }
            if (movie != null) {
                banner = movie.getBanner();
            } else {
                banner = null;
            }
            String imdbId3 = movie != null ? movie.getImdbId() : null;
            if (movie != null) {
                list = j21Var;
            } else {
                list = j21Var;
            }
            return new Movie(str3, str5, str9, str12, num3, str10, str11, d, str8, banner, imdbId3, null, list2, null, list, null, false, 108544, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (r7 == r1) goto L26;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getMovies(int r6, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Movie>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.streamflixreborn.streamflix.providers.CB01Provider.C01101
            if (r0 == 0) goto L13
            r0 = r7
            com.streamflixreborn.streamflix.providers.CB01Provider$getMovies$1 r0 = (com.streamflixreborn.streamflix.providers.CB01Provider.C01101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.CB01Provider$getMovies$1 r0 = new com.streamflixreborn.streamflix.providers.CB01Provider$getMovies$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.o56.d(r7)     // Catch: java.lang.Exception -> L85
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            defpackage.o56.d(r7)     // Catch: java.lang.Exception -> L85
            goto L46
        L36:
            defpackage.o56.d(r7)
            if (r6 > r4) goto L49
            com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service r6 = com.streamflixreborn.streamflix.providers.CB01Provider.service     // Catch: java.lang.Exception -> L85
            r0.label = r4     // Catch: java.lang.Exception -> L85
            java.lang.Object r7 = r6.getHome(r0)     // Catch: java.lang.Exception -> L85
            if (r7 != r1) goto L46
            goto L53
        L46:
            bx0 r7 = (defpackage.bx0) r7     // Catch: java.lang.Exception -> L85
            goto L56
        L49:
            com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service r7 = com.streamflixreborn.streamflix.providers.CB01Provider.service     // Catch: java.lang.Exception -> L85
            r0.label = r3     // Catch: java.lang.Exception -> L85
            java.lang.Object r7 = r7.getMovies(r6, r0)     // Catch: java.lang.Exception -> L85
            if (r7 != r1) goto L54
        L53:
            return r1
        L54:
            bx0 r7 = (defpackage.bx0) r7     // Catch: java.lang.Exception -> L85
        L56:
            java.lang.String r6 = "div.card.mp-post.horizontal"
            f11 r6 = r7.a0(r6)     // Catch: java.lang.Exception -> L85
            java.lang.String r7 = "select(...)"
            defpackage.xv1.e(r6, r7)     // Catch: java.lang.Exception -> L85
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Exception -> L85
            r7.<init>()     // Catch: java.lang.Exception -> L85
            int r0 = r6.size()     // Catch: java.lang.Exception -> L85
            r1 = 0
        L6b:
            if (r1 >= r0) goto L84
            java.lang.Object r2 = r6.get(r1)     // Catch: java.lang.Exception -> L85
            int r1 = r1 + 1
            c11 r2 = (defpackage.c11) r2     // Catch: java.lang.Exception -> L85
            com.streamflixreborn.streamflix.providers.CB01Provider r3 = com.streamflixreborn.streamflix.providers.CB01Provider.INSTANCE     // Catch: java.lang.Exception -> L85
            defpackage.xv1.c(r2)     // Catch: java.lang.Exception -> L85
            com.streamflixreborn.streamflix.models.Movie r2 = r3.parseHomeMovie(r2)     // Catch: java.lang.Exception -> L85
            if (r2 == 0) goto L6b
            r7.add(r2)     // Catch: java.lang.Exception -> L85
            goto L6b
        L84:
            return r7
        L85:
            j21 r6 = defpackage.j21.R
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CB01Provider.getMovies(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People(str, "", null, null, null, null, null, j21.R, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:145:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:146:0x05b4 A[Catch: Exception -> 0x06a1, TRY_LEAVE, TryCatch #15 {Exception -> 0x06a1, blocks: (B:143:0x05ad, B:146:0x05b4), top: B:434:0x05ad }] */
    /* JADX WARN: Code duplicated, block: B:149:0x05be  */
    /* JADX WARN: Code duplicated, block: B:151:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:154:0x0613 A[Catch: Exception -> 0x0692, TRY_LEAVE, TryCatch #27 {Exception -> 0x0692, blocks: (B:152:0x060d, B:154:0x0613), top: B:458:0x060d }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0636  */
    /* JADX WARN: Code duplicated, block: B:160:0x0649 A[Catch: Exception -> 0x0654, TryCatch #24 {Exception -> 0x0654, blocks: (B:158:0x0643, B:160:0x0649, B:163:0x0650), top: B:452:0x0643 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:185:0x076d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0795  */
    /* JADX WARN: Code duplicated, block: B:190:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:193:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:199:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:200:0x0811  */
    /* JADX WARN: Code duplicated, block: B:202:0x0838  */
    /* JADX WARN: Code duplicated, block: B:434:0x05ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x05bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0412  */
    /* JADX WARN: Code duplicated, block: B:65:0x0428  */
    /* JADX WARN: Code duplicated, block: B:67:0x0432  */
    /* JADX WARN: Code duplicated, block: B:70:0x0448  */
    /* JADX WARN: Code duplicated, block: B:75:0x0478  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0491  */
    /* JADX WARN: Code duplicated, block: B:85:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:86:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:88:0x04b8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x0668 -> B:61:0x040c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x0735 -> B:183:0x0753). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:190:0x07b8 -> B:191:0x07c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:201:0x0829 -> B:198:0x07e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:204:0x087d -> B:203:0x0875). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:278:0x0a88 -> B:386:0x0c66). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:364:0x0c03 -> B:386:0x0c66). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:378:0x0c4b -> B:379:0x0c51). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x03ee -> B:61:0x040c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:86:0x04b4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getServers(java.lang.String r47, com.streamflixreborn.streamflix.models.Video.Type r48, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r49) {
        /*
            Method dump skipped, instruction units count: 3232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CB01Provider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0393  */
    /* JADX WARN: Code duplicated, block: B:253:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:256:0x06bd A[LOOP:0: B:251:0x06a6->B:256:0x06bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:384:0x06c4 A[EDGE_INSN: B:384:0x06c4->B:258:0x06c4 BREAK  A[LOOP:0: B:251:0x06a6->B:256:0x06bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0247  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:224:0x0621 -> B:225:0x062f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:292:0x077b -> B:293:0x0783). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getTvShow(java.lang.String r47, defpackage.qj0<? super com.streamflixreborn.streamflix.models.TvShow> r48) {
        /*
            Method dump skipped, instruction units count: 2331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CB01Provider.getTvShow(java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (r7 == r1) goto L26;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getTvShows(int r6, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.TvShow>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.streamflixreborn.streamflix.providers.CB01Provider.C01131
            if (r0 == 0) goto L13
            r0 = r7
            com.streamflixreborn.streamflix.providers.CB01Provider$getTvShows$1 r0 = (com.streamflixreborn.streamflix.providers.CB01Provider.C01131) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.CB01Provider$getTvShows$1 r0 = new com.streamflixreborn.streamflix.providers.CB01Provider$getTvShows$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.o56.d(r7)     // Catch: java.lang.Exception -> L85
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            defpackage.o56.d(r7)     // Catch: java.lang.Exception -> L85
            goto L46
        L36:
            defpackage.o56.d(r7)
            if (r6 > r4) goto L49
            com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service r6 = com.streamflixreborn.streamflix.providers.CB01Provider.service     // Catch: java.lang.Exception -> L85
            r0.label = r4     // Catch: java.lang.Exception -> L85
            java.lang.Object r7 = r6.getTvShows(r0)     // Catch: java.lang.Exception -> L85
            if (r7 != r1) goto L46
            goto L53
        L46:
            bx0 r7 = (defpackage.bx0) r7     // Catch: java.lang.Exception -> L85
            goto L56
        L49:
            com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service r7 = com.streamflixreborn.streamflix.providers.CB01Provider.service     // Catch: java.lang.Exception -> L85
            r0.label = r3     // Catch: java.lang.Exception -> L85
            java.lang.Object r7 = r7.getTvShows(r6, r0)     // Catch: java.lang.Exception -> L85
            if (r7 != r1) goto L54
        L53:
            return r1
        L54:
            bx0 r7 = (defpackage.bx0) r7     // Catch: java.lang.Exception -> L85
        L56:
            java.lang.String r6 = "div.card.mp-post.horizontal"
            f11 r6 = r7.a0(r6)     // Catch: java.lang.Exception -> L85
            java.lang.String r7 = "select(...)"
            defpackage.xv1.e(r6, r7)     // Catch: java.lang.Exception -> L85
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Exception -> L85
            r7.<init>()     // Catch: java.lang.Exception -> L85
            int r0 = r6.size()     // Catch: java.lang.Exception -> L85
            r1 = 0
        L6b:
            if (r1 >= r0) goto L84
            java.lang.Object r2 = r6.get(r1)     // Catch: java.lang.Exception -> L85
            int r1 = r1 + 1
            c11 r2 = (defpackage.c11) r2     // Catch: java.lang.Exception -> L85
            com.streamflixreborn.streamflix.providers.CB01Provider r3 = com.streamflixreborn.streamflix.providers.CB01Provider.INSTANCE     // Catch: java.lang.Exception -> L85
            defpackage.xv1.c(r2)     // Catch: java.lang.Exception -> L85
            com.streamflixreborn.streamflix.models.TvShow r2 = r3.parseHomeTvShow(r2)     // Catch: java.lang.Exception -> L85
            if (r2 == 0) goto L6b
            r7.add(r2)     // Catch: java.lang.Exception -> L85
            goto L6b
        L84:
            return r7
        L85:
            j21 r6 = defpackage.j21.R
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CB01Provider.getTvShows(int, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02c9 A[Catch: Exception -> 0x02e1, TryCatch #2 {Exception -> 0x02e1, blocks: (B:16:0x0044, B:121:0x02b4, B:122:0x02b6, B:124:0x02c9, B:126:0x02dc, B:21:0x0055, B:117:0x02a4, B:114:0x0297, B:118:0x02a7), top: B:134:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02b1, code lost:
    
        if (r2 == r5) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
    
        if (r2 == r5) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service] */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.streamflixreborn.streamflix.providers.CB01Provider$CB01Service] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r27, int r28, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r29) {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.CB01Provider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
