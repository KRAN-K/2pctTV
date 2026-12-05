package com.streamflixreborn.streamflix.providers;

import android.content.Context;
import android.util.Base64;
import android.webkit.CookieManager;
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
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.ArtworkRequestHeaders;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.d76;
import defpackage.dk3;
import defpackage.f11;
import defpackage.go2;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.mx2;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sp1;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ZaluknijProvider implements Provider {
    public static final ZaluknijProvider INSTANCE;
    private static final String TAG = "ZaluknijProvider";
    private static final String baseUrl;
    private static final String language;
    private static final String name;
    private static final go2 providerMutex;
    private static final Service service;
    private static WebViewResolver webViewResolver;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        @mg1
        Object getDocument(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getDocument$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {572, 678, 583, 689, 591}, m = "getDocument")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getDocument(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {174}, m = "getEpisodesBySeason")
    public static final class C04641 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04641(qj0<? super C04641> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {187, 193, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE}, m = "getGenre")
    public static final class C04651 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04651(qj0<? super C04651> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {93}, m = "getHome")
    public static final class C04661 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04661(qj0<? super C04661> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {152}, m = "getMovie")
    public static final class C04671 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04671(qj0<? super C04671> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {133}, m = "getMovies")
    public static final class C04681 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04681(qj0<? super C04681> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {223}, m = "getServers")
    public static final class C04691 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04691(qj0<? super C04691> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {157, 165}, m = "getTvShow")
    public static final class C04701 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04701(qj0<? super C04701> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {145}, m = "getTvShows")
    public static final class C04711 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04711(qj0<? super C04711> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.ZaluknijProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.ZaluknijProvider", f = "ZaluknijProvider.kt", l = {123}, m = "search")
    public static final class C04721 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04721(qj0<? super C04721> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZaluknijProvider.this.search(null, 0, this);
        }
    }

    static {
        ZaluknijProvider zaluknijProvider = new ZaluknijProvider();
        INSTANCE = zaluknijProvider;
        name = "Zaluknij";
        baseUrl = "https://zaluknij.cc";
        language = TranslateLanguage.POLISH;
        providerMutex = new jo2();
        r74 r74Var = new r74(21);
        r74Var.w(zaluknijProvider.getBaseUrl() + "/");
        tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(30L, timeUnit);
        tt2VarA.e(30L, timeUnit);
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.ZaluknijProvider$special$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                dk3 dk3Var = kg3Var.e;
                String strClearanceCookieHeader = ZaluknijProvider.INSTANCE.clearanceCookieHeader(dk3Var.a.i);
                if (strClearanceCookieHeader == null || c24.J(strClearanceCookieHeader) || dk3Var.a("Cookie") != null) {
                    return kg3Var.b(dk3Var);
                }
                ck3 ck3VarB = dk3Var.b();
                ck3VarB.d("Cookie", strClearanceCookieHeader);
                return kg3Var.b(ck3VarB.b());
            }
        });
        r74Var.S = new ut2(tt2VarA);
        r74Var.p(JsoupConverterFactory.Companion.create());
        service = (Service) r74Var.z().b(Service.class);
    }

    private ZaluknijProvider() {
    }

    private final String artworkUrl(String str, String str2) {
        String string = str != null ? c24.p0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str3 = string;
        if (c24.J(str3)) {
            return null;
        }
        return ArtworkRequestHeaders.withHeaders$default(ArtworkRequestHeaders.INSTANCE, str3, str2, null, NetworkClient.USER_AGENT, null, clearanceCookieHeader(str2), 20, null);
    }

    public static /* synthetic */ String artworkUrl$default(ZaluknijProvider zaluknijProvider, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = zaluknijProvider.getBaseUrl();
        }
        return zaluknijProvider.artworkUrl(str, str2);
    }

    private final String blankToNull(String str) {
        String string;
        if (str == null || (string = c24.p0(str).toString()) == null || c24.J(string)) {
            return null;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String clearanceCookieHeader(String str) {
        String str2;
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator it = jc0.v(str, getBaseUrl(), t00.p(getBaseUrl(), "/")).iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            String cookie = cookieManager.getCookie((String) it.next());
            if (cookie != null && !c24.J(cookie)) {
                str2 = cookie;
            }
        } while (str2 == null);
        return str2;
    }

    private final String decodeIframeSrc(String str) {
        if (!c24.J(str)) {
            try {
                byte[] bArrDecode = Base64.decode(str, 0);
                xv1.e(bArrDecode, "decode(...)");
                String string = c24.p0(new String(bArrDecode, u80.a)).toString();
                String strW = new tw1(string).w("src", "");
                if (!c24.J(strW)) {
                    return strW;
                }
                if (k24.u(string, "http", false)) {
                    return string;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    private final String encodeQuery(String str) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(str, u80.a.name());
        xv1.e(strEncode, "encode(...)");
        return strEncode;
    }

    private final Integer extractEpisodeNumber(String str) {
        String str2;
        String str3;
        Integer numK;
        ni3 ni3Var = ni3.IGNORE_CASE;
        int iY = hl0.y(2);
        Pattern patternCompile = Pattern.compile("\\b(?:Odcinek|E)\\s*0*(\\d+)\\b", iY);
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD != null && (str3 = (String) ic0.W(1, b92VarD.a())) != null && (numK = j24.k(str3)) != null) {
            return numK;
        }
        Pattern patternCompile2 = Pattern.compile("e0*(\\d+)\\b", iY);
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher = patternCompile2.matcher(str);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, str);
        if (b92VarA == null || (str2 = (String) ic0.W(1, b92VarA.a())) == null) {
            return null;
        }
        return j24.k(str2);
    }

    private final Integer extractEpisodeNumberFromUrl(String str) {
        String str2;
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("/odcinek-(\\d+)", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD == null || (str2 = (String) ic0.W(1, b92VarD.a())) == null) {
            return null;
        }
        return j24.k(str2);
    }

    private final Integer extractSeasonNumber(String str) {
        String str2;
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("\\b(?:Sezon|S)\\s*0*(\\d+)\\b", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
        if (b92VarD == null || (str2 = (String) ic0.W(1, b92VarD.a())) == null) {
            return null;
        }
        return j24.k(str2);
    }

    private final String extractYear(String str) {
        Matcher matcherY = t00.y("\\b(19|20)\\d{2}\\b", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        if (b92VarA != null) {
            return b92VarA.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x0114  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    /* JADX WARN: Code duplicated, block: B:79:0x0170  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [bx0, java.lang.Object, rq2] */
    /* JADX WARN: Type inference failed for: r0v30, types: [bx0, java.lang.Object, rq2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.streamflixreborn.streamflix.providers.ZaluknijProvider$Service] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.streamflixreborn.streamflix.providers.ZaluknijProvider] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [com.streamflixreborn.streamflix.providers.ZaluknijProvider] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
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
    public final Object getDocument(String str, qj0<? super bx0> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        ZaluknijProvider zaluknijProvider;
        jo2 jo2Var;
        go2 go2Var;
        ZaluknijProvider zaluknijProvider2;
        ?? r4;
        int i;
        jo2 jo2Var2;
        ?? r5;
        go2 go2Var2;
        ZaluknijProvider zaluknijProvider3;
        Object obj;
        ?? r6;
        ?? r3;
        ?? r7;
        Object obj2;
        ?? r8;
        ?? r9;
        ?? r2 = str;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object document = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass2.label;
        try {
            try {
                if (i3 == 0) {
                    o56.d(document);
                    try {
                        ?? r0 = service;
                        anonymousClass2.L$0 = this;
                        anonymousClass2.L$1 = r2;
                        anonymousClass2.label = 1;
                        document = r0.getDocument(r2, anonymousClass2);
                        if (document != tk0Var) {
                            zaluknijProvider = this;
                            r2 = r2;
                        }
                    } catch (sp1 e) {
                        e = e;
                        zaluknijProvider = this;
                        i = e.R;
                        if (i == 403 && i != 503) {
                            throw e;
                        }
                        go2 go2Var3 = providerMutex;
                        anonymousClass2.L$0 = zaluknijProvider;
                        anonymousClass2.L$1 = r2;
                        anonymousClass2.L$2 = go2Var3;
                        anonymousClass2.label = 2;
                        jo2Var2 = (jo2) go2Var3;
                        if (jo2Var2.d(anonymousClass2) != tk0Var) {
                            r5 = r2;
                            go2Var2 = jo2Var2;
                            zaluknijProvider3 = zaluknijProvider;
                            WebViewResolver resolver = INSTANCE.getResolver();
                            anonymousClass2.L$0 = zaluknijProvider3;
                            anonymousClass2.L$1 = r5;
                            anonymousClass2.L$2 = go2Var2;
                            anonymousClass2.label = 3;
                            obj = WebViewResolver.get$default(resolver, r5, null, null, null, null, false, anonymousClass2, 62, null);
                            if (obj != tk0Var) {
                                r6 = zaluknijProvider3;
                                document = obj;
                                r3 = r5;
                                r2 = go2Var2;
                                String str2 = (String) document;
                                ((jo2) r2).e(null);
                                r6.promoteClearanceCookies(r3);
                                ?? B = mx2.b(str2, "");
                                B.L(r3);
                                return B;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        zaluknijProvider = this;
                        if (zaluknijProvider.looksLikeClearanceFailure(e)) {
                            throw e;
                        }
                        e.getMessage();
                        go2 go2Var4 = providerMutex;
                        anonymousClass2.L$0 = zaluknijProvider;
                        anonymousClass2.L$1 = r2;
                        anonymousClass2.L$2 = go2Var4;
                        anonymousClass2.label = 4;
                        jo2Var = (jo2) go2Var4;
                        if (jo2Var.d(anonymousClass2) != tk0Var) {
                            ?? r16 = r2;
                            go2Var = jo2Var;
                            zaluknijProvider2 = zaluknijProvider;
                            r4 = r16;
                            WebViewResolver resolver2 = INSTANCE.getResolver();
                            anonymousClass2.L$0 = zaluknijProvider2;
                            anonymousClass2.L$1 = r4;
                            anonymousClass2.L$2 = go2Var;
                            anonymousClass2.label = 5;
                            r7 = r4;
                            obj2 = WebViewResolver.get$default(resolver2, r7, null, null, null, null, false, anonymousClass2, 62, null);
                            if (obj2 == tk0Var) {
                                r8 = zaluknijProvider2;
                                document = obj2;
                                r9 = r7;
                                r2 = go2Var;
                                String str3 = (String) document;
                                ((jo2) r2).e(null);
                                r8.promoteClearanceCookies(r9);
                                ?? B2 = mx2.b(str3, "");
                                B2.L(r9);
                                return B2;
                            }
                        }
                    }
                    return tk0Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        go2 go2Var5 = (go2) anonymousClass2.L$2;
                        String str4 = (String) anonymousClass2.L$1;
                        ZaluknijProvider zaluknijProvider4 = (ZaluknijProvider) anonymousClass2.L$0;
                        o56.d(document);
                        zaluknijProvider3 = zaluknijProvider4;
                        r5 = str4;
                        go2Var2 = go2Var5;
                        WebViewResolver resolver3 = INSTANCE.getResolver();
                        anonymousClass2.L$0 = zaluknijProvider3;
                        anonymousClass2.L$1 = r5;
                        anonymousClass2.L$2 = go2Var2;
                        anonymousClass2.label = 3;
                        obj = WebViewResolver.get$default(resolver3, r5, null, null, null, null, false, anonymousClass2, 62, null);
                        if (obj != tk0Var) {
                            r6 = zaluknijProvider3;
                            document = obj;
                            r3 = r5;
                            r2 = go2Var2;
                        }
                        return tk0Var;
                    }
                    if (i3 != 3) {
                        if (i3 == 4) {
                            go2 go2Var6 = (go2) anonymousClass2.L$2;
                            String str5 = (String) anonymousClass2.L$1;
                            ZaluknijProvider zaluknijProvider5 = (ZaluknijProvider) anonymousClass2.L$0;
                            o56.d(document);
                            zaluknijProvider2 = zaluknijProvider5;
                            go2Var = go2Var6;
                            r4 = str5;
                            WebViewResolver resolver4 = INSTANCE.getResolver();
                            anonymousClass2.L$0 = zaluknijProvider2;
                            anonymousClass2.L$1 = r4;
                            anonymousClass2.L$2 = go2Var;
                            anonymousClass2.label = 5;
                            r7 = r4;
                            obj2 = WebViewResolver.get$default(resolver4, r7, null, null, null, null, false, anonymousClass2, 62, null);
                            if (obj2 == tk0Var) {
                                return tk0Var;
                            }
                            r8 = zaluknijProvider2;
                            document = obj2;
                            r9 = r7;
                            r2 = go2Var;
                        } else {
                            if (i3 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            go2 go2Var7 = (go2) anonymousClass2.L$2;
                            String str6 = (String) anonymousClass2.L$1;
                            ZaluknijProvider zaluknijProvider6 = (ZaluknijProvider) anonymousClass2.L$0;
                            o56.d(document);
                            r2 = go2Var7;
                            r9 = str6;
                            r8 = zaluknijProvider6;
                        }
                        String str7 = (String) document;
                        ((jo2) r2).e(null);
                        r8.promoteClearanceCookies(r9);
                        ?? B3 = mx2.b(str7, "");
                        B3.L(r9);
                        return B3;
                    }
                    go2 go2Var8 = (go2) anonymousClass2.L$2;
                    String str8 = (String) anonymousClass2.L$1;
                    ZaluknijProvider zaluknijProvider7 = (ZaluknijProvider) anonymousClass2.L$0;
                    o56.d(document);
                    r2 = go2Var8;
                    r3 = str8;
                    r6 = zaluknijProvider7;
                    String str9 = (String) document;
                    ((jo2) r2).e(null);
                    r6.promoteClearanceCookies(r3);
                    ?? B4 = mx2.b(str9, "");
                    B4.L(r3);
                    return B4;
                }
                r2 = (String) anonymousClass2.L$1;
                zaluknijProvider = (ZaluknijProvider) anonymousClass2.L$0;
                try {
                    o56.d(document);
                    r2 = r2;
                } catch (sp1 e3) {
                    e = e3;
                    i = e.R;
                    if (i == 403) {
                    }
                    go2 go2Var9 = providerMutex;
                    anonymousClass2.L$0 = zaluknijProvider;
                    anonymousClass2.L$1 = r2;
                    anonymousClass2.L$2 = go2Var9;
                    anonymousClass2.label = 2;
                    jo2Var2 = (jo2) go2Var9;
                    if (jo2Var2.d(anonymousClass2) != tk0Var) {
                        r5 = r2;
                        go2Var2 = jo2Var2;
                        zaluknijProvider3 = zaluknijProvider;
                        WebViewResolver resolver5 = INSTANCE.getResolver();
                        anonymousClass2.L$0 = zaluknijProvider3;
                        anonymousClass2.L$1 = r5;
                        anonymousClass2.L$2 = go2Var2;
                        anonymousClass2.label = 3;
                        obj = WebViewResolver.get$default(resolver5, r5, null, null, null, null, false, anonymousClass2, 62, null);
                        if (obj != tk0Var) {
                            r6 = zaluknijProvider3;
                            document = obj;
                            r3 = r5;
                            r2 = go2Var2;
                            String str10 = (String) document;
                            ((jo2) r2).e(null);
                            r6.promoteClearanceCookies(r3);
                            ?? B5 = mx2.b(str10, "");
                            B5.L(r3);
                            return B5;
                        }
                    }
                    return tk0Var;
                } catch (Exception e4) {
                    e = e4;
                    if (zaluknijProvider.looksLikeClearanceFailure(e)) {
                        throw e;
                    }
                    e.getMessage();
                    go2 go2Var10 = providerMutex;
                    anonymousClass2.L$0 = zaluknijProvider;
                    anonymousClass2.L$1 = r2;
                    anonymousClass2.L$2 = go2Var10;
                    anonymousClass2.label = 4;
                    jo2Var = (jo2) go2Var10;
                    if (jo2Var.d(anonymousClass2) != tk0Var) {
                        ?? r17 = r2;
                        go2Var = jo2Var;
                        zaluknijProvider2 = zaluknijProvider;
                        r4 = r17;
                        WebViewResolver resolver6 = INSTANCE.getResolver();
                        anonymousClass2.L$0 = zaluknijProvider2;
                        anonymousClass2.L$1 = r4;
                        anonymousClass2.L$2 = go2Var;
                        anonymousClass2.label = 5;
                        r7 = r4;
                        obj2 = WebViewResolver.get$default(resolver6, r7, null, null, null, null, false, anonymousClass2, 62, null);
                        if (obj2 == tk0Var) {
                            r8 = zaluknijProvider2;
                            document = obj2;
                            r9 = r7;
                            r2 = go2Var;
                            String str11 = (String) document;
                            ((jo2) r2).e(null);
                            r8.promoteClearanceCookies(r9);
                            ?? B6 = mx2.b(str11, "");
                            B6.L(r9);
                            return B6;
                        }
                    }
                    return tk0Var;
                }
                bx0 bx0Var = (bx0) document;
                String strV = bx0Var.V();
                xv1.c(strV);
                if (zaluknijProvider.requiresClearance(strV)) {
                    throw new IllegalStateException("Cloudflare clearance required");
                }
                return bx0Var;
            } catch (Throwable th) {
                ((jo2) r2).e(null);
                throw th;
            }
        } catch (Throwable th2) {
            ((jo2) r2).e(null);
            throw th2;
        }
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

    private final String itemKey(AppAdapter.Item item) {
        if (item instanceof Movie) {
            return t00.z("movie:", ((Movie) item).getId());
        }
        if (item instanceof TvShow) {
            return t00.z("tv:", ((TvShow) item).getId());
        }
        return item instanceof Genre ? t00.z("genre:", ((Genre) item).getId()) : item.toString();
    }

    private final boolean looksLikeClearanceFailure(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        return c24.w(message, "Cloudflare clearance required", true) || c24.w(message, "Just a moment", true) || c24.w(message, "Checking your browser", true) || c24.w(message, "cf-browser-verification", true);
    }

    private final c11 nextContentBlock(c11 c11Var) {
        for (c11 c11VarW = c11Var.W(); c11VarW != null; c11VarW = c11VarW.W()) {
            if (c11VarW.U("row") || c11VarW.U("list-group")) {
                return c11VarW;
            }
        }
        return null;
    }

    private final Episode parseEpisode(c11 c11Var, String str) {
        String strE = c11Var.e("href");
        if (c24.J(strE)) {
            strE = c11Var.h("href");
        }
        String str2 = strE;
        xv1.c(str2);
        if (c24.J(str2)) {
            return null;
        }
        String strD0 = c11Var.d0();
        xv1.e(strD0, "text(...)");
        Integer numExtractEpisodeNumber = extractEpisodeNumber(strD0);
        if (numExtractEpisodeNumber == null) {
            return null;
        }
        int iIntValue = numExtractEpisodeNumber.intValue();
        String strD1 = c11Var.d0();
        xv1.e(strD1, "text(...)");
        String string = c24.p0(c24.f0(strD1, "] ", strD1)).toString();
        if (c24.J(string)) {
            string = cd2.l(iIntValue, "Odcinek ");
        }
        return new Episode(str2, iIntValue, string, null, str, null, null, null, 232, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<AppAdapter.Item> parseHomeEpisodes(c11 c11Var) {
        String strBlankToNull;
        String strD0;
        String strD1;
        f11 f11VarA0 = c11Var.a0("a.list-group-item[href*=\"/serial-online/\"]");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var2 = (c11) obj;
            String strE = c11Var2.e("href");
            if (c24.J(strE)) {
                strE = c11Var2.h("href");
            }
            String str = strE;
            xv1.c(str);
            Object tvShow = null;
            if (!c24.J(str)) {
                c11 c11VarB0 = c11Var2.b0(".ep-code");
                String strD2 = c11VarB0 != null ? c11VarB0.d0() : null;
                if (strD2 == null) {
                    strD2 = "";
                }
                ZaluknijProvider zaluknijProvider = INSTANCE;
                Integer numExtractEpisodeNumber = zaluknijProvider.extractEpisodeNumber(strD2);
                if (numExtractEpisodeNumber != null || (numExtractEpisodeNumber = zaluknijProvider.extractEpisodeNumberFromUrl(str)) != null) {
                    int iIntValue = numExtractEpisodeNumber.intValue();
                    Integer numExtractSeasonNumber = zaluknijProvider.extractSeasonNumber(strD2);
                    int iIntValue2 = numExtractSeasonNumber != null ? numExtractSeasonNumber.intValue() : 1;
                    String strL0 = c24.l0(c24.l0(str, "/"), "/");
                    c11 c11VarB1 = c11Var2.b0(".ep-title");
                    if ((c11VarB1 == null || (strD1 = c11VarB1.d0()) == null || (strBlankToNull = c24.p0(strD1).toString()) == null) && (strBlankToNull = zaluknijProvider.blankToNull(c11Var2.h("title"))) == null) {
                        strBlankToNull = t00.m(c11Var2, "text(...)");
                    }
                    c11 c11VarB2 = c11Var2.b0(".badge");
                    String string = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) ? null : c24.p0(strD0).toString();
                    c11 c11VarB3 = c11Var2.b0("img");
                    if (c11VarB3 != null) {
                        String strBlankToNull2 = zaluknijProvider.blankToNull(c11VarB3.h("src"));
                        if (strBlankToNull2 == null) {
                            strBlankToNull2 = zaluknijProvider.blankToNull(c11VarB3.h("data-src"));
                        }
                        tvShow = zaluknijProvider.artworkUrl(strBlankToNull2, zaluknijProvider.getBaseUrl());
                    }
                    String str2 = tvShow;
                    tvShow = new TvShow(str, strBlankToNull, string, null, null, null, null, null, str2, str2, null, null, v66.p(new Season(strL0, iIntValue2, cd2.l(iIntValue2, "Sezon "), str2, null, v66.p(new Episode(str, iIntValue, strBlankToNull, null, str2, string, null, null, 200, null)), 16, null)), null, null, null, null, false, 257272, null);
                }
            }
            if (tvShow != null) {
                arrayListU.add(tvShow);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj2 = arrayListU.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj2))) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    private final List<AppAdapter.Item> parseHomeItems(c11 c11Var, c11 c11Var2) {
        String strD0 = c11Var.d0();
        xv1.e(strD0, "text(...)");
        if (!c24.w(strD0, "Ostatnio dodane odcinki", true)) {
            LinkedHashSet<String> linkedHashSetP = c11Var2.P();
            if (!linkedHashSetP.isEmpty()) {
                for (String str : linkedHashSetP) {
                    xv1.c(str);
                    if (c24.w(str, "episode", true)) {
                    }
                }
            }
            return parseHomeMovies(c11Var2);
        }
        return parseHomeEpisodes(c11Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<AppAdapter.Item> parseHomeMovies(c11 c11Var) {
        String strD0;
        String strD1;
        f11 f11VarA0 = c11Var.a0("a[href]");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var2 = (c11) obj;
            String strE = c11Var2.e("href");
            if (c24.J(strE)) {
                strE = c11Var2.h("href");
            }
            String str = strE;
            xv1.c(str);
            Object movie = null;
            if (c24.w(str, "/film/", false)) {
                c11 c11VarB0 = c11Var2.b0("img");
                ZaluknijProvider zaluknijProvider = INSTANCE;
                String strBlankToNull = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("src") : null);
                if (strBlankToNull == null) {
                    strBlankToNull = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("data-src") : null);
                }
                String strArtworkUrl = zaluknijProvider.artworkUrl(strBlankToNull, zaluknijProvider.getBaseUrl());
                String strBlankToNull2 = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("alt") : null);
                if (strBlankToNull2 == null && (strBlankToNull2 = zaluknijProvider.blankToNull(c11Var2.h("title"))) == null) {
                    c11 c11VarB1 = c11Var2.b0(".title");
                    strBlankToNull2 = zaluknijProvider.blankToNull((c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) ? null : c24.p0(strD1).toString());
                    if (strBlankToNull2 == null) {
                        strBlankToNull2 = t00.m(c11Var2, "text(...)");
                    }
                }
                String str2 = strBlankToNull2;
                c11 c11VarB2 = c11Var2.b0(".year");
                if (c11VarB2 != null && (strD0 = c11VarB2.d0()) != null) {
                    movie = zaluknijProvider.extractYear(strD0);
                }
                movie = new Movie(str, str2, null, movie, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, false, 130292, null);
            }
            if (movie != null) {
                arrayListU.add(movie);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj2 = arrayListU.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj2))) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    private final Movie parseMovie(bx0 bx0Var, String str) {
        String string;
        String string2;
        String strD0;
        String strD1;
        c11 c11VarB0 = bx0Var.b0("h1");
        if (c11VarB0 == null || (strD1 = c11VarB0.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
            String strI0 = bx0Var.i0();
            xv1.e(strI0, "title(...)");
            string = c24.p0(c24.i0(strI0, " - ", strI0)).toString();
        }
        String str2 = string;
        c11 c11VarB1 = bx0Var.b0("meta[property=og:image]");
        String str3 = null;
        String strBlankToNull = blankToNull(c11VarB1 != null ? c11VarB1.h("content") : null);
        if (strBlankToNull == null) {
            c11 c11VarB2 = bx0Var.b0("#single-poster img");
            strBlankToNull = blankToNull(c11VarB2 != null ? c11VarB2.h("src") : null);
        }
        String strArtworkUrl = artworkUrl(strBlankToNull, str);
        c11 c11VarB3 = bx0Var.b0("p.description");
        String string3 = (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null) ? null : c24.p0(strD0).toString();
        if (string3 != null && (string2 = c24.p0(c24.f0(string3, " - ", string3)).toString()) != null) {
            str3 = c24.J(string2) ? string3 : string2;
        }
        return new Movie(str, str2, str3, extractYear(str2), null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, false, 130288, null);
    }

    private final List<AppAdapter.Item> parseSearchResults(bx0 bx0Var) {
        Object tvShow;
        String strD0;
        String strD1;
        f11 f11VarA0 = bx0Var.a0("#advanced-search a.item[href]");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var = (c11) obj;
            String strE = c11Var.e("href");
            if (c24.J(strE)) {
                strE = c11Var.h("href");
            }
            String str = strE;
            xv1.c(str);
            Object obj2 = null;
            if (!c24.J(str)) {
                c11 c11VarB0 = c11Var.b0("img");
                ZaluknijProvider zaluknijProvider = INSTANCE;
                String strBlankToNull = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("src") : null);
                if (strBlankToNull == null) {
                    strBlankToNull = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("data-src") : null);
                }
                String strArtworkUrl = zaluknijProvider.artworkUrl(strBlankToNull, zaluknijProvider.getBaseUrl());
                String strBlankToNull2 = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("alt") : null);
                if (strBlankToNull2 == null && (strBlankToNull2 = zaluknijProvider.blankToNull(c11Var.h("title"))) == null) {
                    c11 c11VarB1 = c11Var.b0(".title");
                    strBlankToNull2 = zaluknijProvider.blankToNull((c11VarB1 == null || (strD1 = c11VarB1.d0()) == null) ? null : c24.p0(strD1).toString());
                    if (strBlankToNull2 == null) {
                        strBlankToNull2 = t00.m(c11Var, "text(...)");
                    }
                }
                c11 c11VarB2 = c11Var.b0(".description");
                String strBlankToNull3 = zaluknijProvider.blankToNull((c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) ? null : c24.p0(strD0).toString());
                String strH = c11Var.h("title");
                xv1.e(strH, "attr(...)");
                String strExtractYear = zaluknijProvider.extractYear(strH);
                if (c24.w(str, "/film/", false)) {
                    tvShow = new Movie(str, strBlankToNull2, strBlankToNull3, strExtractYear, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, false, 130288, null);
                } else {
                    String str2 = strBlankToNull2;
                    if (c24.w(str, "/serial-online/", false)) {
                        tvShow = new TvShow(str, str2, strBlankToNull3, null, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, null, false, 261368, null);
                    }
                }
                obj2 = tvShow;
            }
            if (obj2 != null) {
                arrayListU.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj3 = arrayListU.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj3))) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    private final Season parseSeason(c11 c11Var, String str, String str2) {
        String strD0;
        c11 c11VarB0 = c11Var.b0("> span");
        String string = (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null) ? null : c24.p0(strD0).toString();
        if (string == null) {
            string = "";
        }
        Integer numExtractSeasonNumber = extractSeasonNumber(string);
        if (numExtractSeasonNumber == null) {
            return null;
        }
        int iIntValue = numExtractSeasonNumber.intValue();
        f11 f11VarA0 = c11Var.a0("ul > li > a[href*=\"/odcinek-\"]");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var2 = (c11) obj;
            ZaluknijProvider zaluknijProvider = INSTANCE;
            xv1.c(c11Var2);
            Episode episode = zaluknijProvider.parseEpisode(c11Var2, str2);
            if (episode != null) {
                arrayListU.add(episode);
            }
        }
        List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.ZaluknijProvider$parseSeason$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
            }
        }, arrayListU);
        String strM = cd2.m(iIntValue, str, "|");
        if (c24.J(string)) {
            string = cd2.l(iIntValue, "Sezon ");
        }
        return new Season(strM, iIntValue, string, str2, null, listO0, 16, null);
    }

    private final List<AppAdapter.Item> parseTiles(c11 c11Var) {
        Object tvShow;
        String strD0;
        f11 f11VarA0 = c11Var.a0("div.tile > a[href]");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var2 = (c11) obj;
            String strE = c11Var2.e("href");
            if (c24.J(strE)) {
                strE = c11Var2.h("href");
            }
            String str = strE;
            xv1.c(str);
            Object obj2 = null;
            if (!c24.J(str)) {
                c11 c11VarB0 = c11Var2.b0("img");
                ZaluknijProvider zaluknijProvider = INSTANCE;
                String strBlankToNull = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("alt") : null);
                if (strBlankToNull == null && (strBlankToNull = zaluknijProvider.blankToNull(c11Var2.h("title"))) == null) {
                    c11 c11VarB1 = c11Var2.b0(".info-bar .title");
                    strBlankToNull = zaluknijProvider.blankToNull(c11VarB1 != null ? c11VarB1.X() : null);
                    if (strBlankToNull == null) {
                        strBlankToNull = t00.m(c11Var2, "text(...)");
                    }
                }
                String strBlankToNull2 = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("src") : null);
                if (strBlankToNull2 == null) {
                    strBlankToNull2 = zaluknijProvider.blankToNull(c11VarB0 != null ? c11VarB0.h("data-src") : null);
                }
                String strArtworkUrl = zaluknijProvider.artworkUrl(strBlankToNull2, zaluknijProvider.getBaseUrl());
                c11 c11VarB2 = c11Var2.b0(".year");
                String strExtractYear = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) ? null : zaluknijProvider.extractYear(strD0);
                if (c24.w(str, "/film/", false)) {
                    tvShow = new Movie(str, strBlankToNull, null, strExtractYear, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, false, 130292, null);
                } else if (c24.w(str, "/serial-online/", false)) {
                    tvShow = new TvShow(str, strBlankToNull, null, null, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, null, null, null, null, null, false, 261372, null);
                }
                obj2 = tvShow;
            }
            if (obj2 != null) {
                arrayListU.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i < size2) {
            Object obj3 = arrayListU.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj3))) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    private final TvShow parseTvShow(bx0 bx0Var, String str) {
        String string;
        String strD0;
        String strD1;
        String string2;
        String strD2;
        c11 c11VarB0 = bx0Var.b0("h1");
        if (c11VarB0 == null || (strD2 = c11VarB0.d0()) == null || (string = c24.p0(strD2).toString()) == null) {
            c11 c11VarB1 = bx0Var.b0("h2");
            if (c11VarB1 == null || (strD0 = c11VarB1.d0()) == null) {
                String strI0 = bx0Var.i0();
                xv1.e(strI0, "title(...)");
                string = c24.p0(c24.i0(strI0, " - ", strI0)).toString();
            } else {
                string = c24.p0(strD0).toString();
            }
        }
        c11 c11VarB2 = bx0Var.b0("meta[property=og:image]");
        String str2 = null;
        String strBlankToNull = blankToNull(c11VarB2 != null ? c11VarB2.h("content") : null);
        if (strBlankToNull == null) {
            c11 c11VarB3 = bx0Var.b0("#single-poster img");
            strBlankToNull = blankToNull(c11VarB3 != null ? c11VarB3.h("src") : null);
        }
        String strArtworkUrl = artworkUrl(strBlankToNull, str);
        c11 c11VarB4 = bx0Var.b0("p.description");
        if (c11VarB4 != null && (strD1 = c11VarB4.d0()) != null && (string2 = c24.p0(strD1).toString()) != null && !c24.J(string2)) {
            str2 = string2;
        }
        String str3 = str2;
        f11 f11VarA0 = bx0Var.a0("ul#episode-list > li");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            ZaluknijProvider zaluknijProvider = INSTANCE;
            xv1.c(c11Var);
            Season season = zaluknijProvider.parseSeason(c11Var, str, strArtworkUrl);
            if (season != null) {
                arrayListU.add(season);
            }
        }
        return new TvShow(str, string, str3, null, null, null, null, null, strArtworkUrl, strArtworkUrl, null, null, ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.ZaluknijProvider$parseTvShow$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t).getNumber()), Integer.valueOf(((Season) t2).getNumber()));
            }
        }, arrayListU), null, null, null, null, false, 257272, null);
    }

    private final void promoteClearanceCookies(String str) {
        String str2;
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator it = jc0.v(str, getBaseUrl(), t00.p(getBaseUrl(), "/")).iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            String cookie = cookieManager.getCookie((String) it.next());
            if (cookie != null && !c24.J(cookie)) {
                str2 = cookie;
            }
        } while (str2 == null);
        if (str2 == null) {
            str2 = "";
        }
        if (c24.J(str2)) {
            return;
        }
        int i = 0;
        List listA0 = c24.a0(str2, new String[]{";"}, 0, 6);
        ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
        Iterator it2 = listA0.iterator();
        while (it2.hasNext()) {
            arrayList.add(c24.p0((String) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!c24.J((String) obj)) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            String strConcat = (String) obj2;
            if (!c24.w(strConcat, "Path=", true)) {
                strConcat = strConcat.concat("; Path=/");
            }
            ZaluknijProvider zaluknijProvider = INSTANCE;
            Iterator it3 = ic0.O(jc0.v(str, zaluknijProvider.getBaseUrl(), t00.p(zaluknijProvider.getBaseUrl(), "/"))).iterator();
            while (it3.hasNext()) {
                cookieManager.setCookie((String) it3.next(), strConcat);
            }
        }
        cookieManager.flush();
    }

    private final boolean requiresClearance(String str) {
        return c24.w(str, "cf-browser-verification", true) || c24.w(str, "Checking your browser", true) || c24.w(str, "Just a moment...", true);
    }

    private final String toAbsoluteUrl(String str) {
        if (k24.u(str, "http", false)) {
            return str;
        }
        return k24.u(str, "/", false) ? t00.p(getBaseUrl(), str) : sc0.f(getBaseUrl(), "/", str);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) throws Exception {
        C04641 c04641;
        String strI0;
        Integer numK;
        int iIntValue;
        ZaluknijProvider zaluknijProvider;
        ZaluknijProvider zaluknijProvider2;
        Object next;
        if (qj0Var instanceof C04641) {
            c04641 = (C04641) qj0Var;
            int i = c04641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04641.label = i - Integer.MIN_VALUE;
            } else {
                c04641 = new C04641(qj0Var);
            }
        } else {
            c04641 = new C04641(qj0Var);
        }
        Object document = c04641.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04641.label;
        List<Episode> list = j21.R;
        if (i2 == 0) {
            o56.d(document);
            strI0 = c24.i0(str, "|", str);
            if (c24.J(strI0)) {
                strI0 = null;
            }
            if (strI0 == null || (numK = j24.k(c24.f0(str, "|", str))) == null) {
                return list;
            }
            iIntValue = numK.intValue();
            String absoluteUrl = toAbsoluteUrl(strI0);
            c04641.L$0 = this;
            c04641.L$1 = strI0;
            c04641.L$2 = this;
            c04641.I$0 = iIntValue;
            c04641.label = 1;
            document = getDocument(absoluteUrl, c04641);
            if (document == tk0Var) {
                return tk0Var;
            }
            zaluknijProvider = this;
            zaluknijProvider2 = zaluknijProvider;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iIntValue = c04641.I$0;
            zaluknijProvider2 = (ZaluknijProvider) c04641.L$2;
            strI0 = (String) c04641.L$1;
            zaluknijProvider = (ZaluknijProvider) c04641.L$0;
            o56.d(document);
        }
        Iterator<T> it = zaluknijProvider2.parseTvShow((bx0) document, zaluknijProvider.toAbsoluteUrl(strI0)).getSeasons().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Season) next).getNumber() != iIntValue);
        Season season = (Season) next;
        List<Episode> episodes = season != null ? season.getEpisodes() : null;
        if (episodes != null) {
            list = episodes;
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.ZaluknijProvider$getEpisodesBySeason$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
            }
        }, list);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x015e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (r11 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        if (r11 == r1) goto L53;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getGenre(java.lang.String r10, int r11, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Genre> r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.ZaluknijProvider.getGenre(java.lang.String, int, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) throws Exception {
        C04661 c04661;
        if (qj0Var instanceof C04661) {
            c04661 = (C04661) qj0Var;
            int i = c04661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04661.label = i - Integer.MIN_VALUE;
            } else {
                c04661 = new C04661(qj0Var);
            }
        } else {
            c04661 = new C04661(qj0Var);
        }
        Object document = c04661.result;
        Object obj = tk0.R;
        int i2 = c04661.label;
        if (i2 == 0) {
            o56.d(document);
            String baseUrl2 = getBaseUrl();
            c04661.label = 1;
            document = getDocument(baseUrl2, c04661);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(document);
        }
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = ((bx0) document).a0("h3.section-title");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj2;
            String strM = t00.m(c11Var, "text(...)");
            if (strM == null) {
                strM = "";
            }
            ZaluknijProvider zaluknijProvider = INSTANCE;
            c11 c11VarNextContentBlock = zaluknijProvider.nextContentBlock(c11Var);
            if (c11VarNextContentBlock != null) {
                List listP0 = ic0.p0(zaluknijProvider.parseHomeItems(c11Var, c11VarNextContentBlock), 20);
                if (!listP0.isEmpty()) {
                    arrayList.add(new Category(strM, listP0));
                }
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
        String strArtworkUrl$default = artworkUrl$default(this, t00.p(getBaseUrl(), "/public/dist/images/favicon.png"), null, 2, null);
        return strArtworkUrl$default == null ? t00.p(getBaseUrl(), "/public/dist/images/favicon.png") : strArtworkUrl$default;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        C04671 c04671;
        String str2;
        ZaluknijProvider zaluknijProvider;
        if (qj0Var instanceof C04671) {
            c04671 = (C04671) qj0Var;
            int i = c04671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04671.label = i - Integer.MIN_VALUE;
            } else {
                c04671 = new C04671(qj0Var);
            }
        } else {
            c04671 = new C04671(qj0Var);
        }
        Object document = c04671.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04671.label;
        if (i2 == 0) {
            o56.d(document);
            String absoluteUrl = toAbsoluteUrl(str);
            c04671.L$0 = absoluteUrl;
            c04671.L$1 = this;
            c04671.label = 1;
            document = getDocument(absoluteUrl, c04671);
            if (document == tk0Var) {
                return tk0Var;
            }
            str2 = absoluteUrl;
            zaluknijProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zaluknijProvider = (ZaluknijProvider) c04671.L$1;
            str2 = (String) c04671.L$0;
            o56.d(document);
        }
        return zaluknijProvider.parseMovie((bx0) document, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) throws Exception {
        C04681 c04681;
        ZaluknijProvider zaluknijProvider;
        if (qj0Var instanceof C04681) {
            c04681 = (C04681) qj0Var;
            int i2 = c04681.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04681.label = i2 - Integer.MIN_VALUE;
            } else {
                c04681 = new C04681(qj0Var);
            }
        } else {
            c04681 = new C04681(qj0Var);
        }
        Object document = c04681.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04681.label;
        if (i3 == 0) {
            o56.d(document);
            String strP = i <= 1 ? t00.p(getBaseUrl(), "/filmy-online/") : cd2.m(i, getBaseUrl(), "/filmy-online/?page=");
            c04681.L$0 = this;
            c04681.label = 1;
            document = getDocument(strP, c04681);
            if (document == tk0Var) {
                return tk0Var;
            }
            zaluknijProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zaluknijProvider = (ZaluknijProvider) c04681.L$0;
            o56.d(document);
        }
        List<AppAdapter.Item> tiles = zaluknijProvider.parseTiles((c11) document);
        ArrayList arrayList = new ArrayList();
        for (Object obj : tiles) {
            if (obj instanceof Movie) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            if (hashSet.add(((Movie) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People(str, str, null, null, null, null, null, j21.R, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) throws Exception {
        C04691 c04691;
        String strD0;
        String strD1;
        if (qj0Var instanceof C04691) {
            c04691 = (C04691) qj0Var;
            int i = c04691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04691.label = i - Integer.MIN_VALUE;
            } else {
                c04691 = new C04691(qj0Var);
            }
        } else {
            c04691 = new C04691(qj0Var);
        }
        Object document = c04691.result;
        Object obj = tk0.R;
        int i2 = c04691.label;
        if (i2 == 0) {
            o56.d(document);
            String absoluteUrl = toAbsoluteUrl(str);
            c04691.label = 1;
            document = getDocument(absoluteUrl, c04691);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(document);
        }
        f11 f11VarA0 = ((bx0) document).a0("div#link-list tbody tr");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB0 = c11Var.b0("a[href]");
            Object server = null;
            if (c11VarB0 != null) {
                String strE = c11VarB0.e("href");
                if (c24.J(strE)) {
                    strE = c11VarB0.h("href");
                }
                xv1.c(strE);
                if (!c24.J(strE)) {
                    f11 f11VarA1 = c11Var.a0("td");
                    ZaluknijProvider zaluknijProvider = INSTANCE;
                    c11 c11VarB1 = c11VarB0.b0("img");
                    String strBlankToNull = zaluknijProvider.blankToNull(c11VarB1 != null ? c11VarB1.h("alt") : null);
                    if (strBlankToNull == null) {
                        strBlankToNull = t00.m(c11VarB0, "text(...)");
                    }
                    xv1.c(f11VarA1);
                    c11 c11Var2 = (c11) ic0.W(2, f11VarA1);
                    String string = (c11Var2 == null || (strD1 = c11Var2.d0()) == null) ? null : c24.p0(strD1).toString();
                    if (string == null) {
                        string = "";
                    }
                    c11 c11Var3 = (c11) ic0.W(3, f11VarA1);
                    if (c11Var3 != null && (strD0 = c11Var3.d0()) != null) {
                        server = c24.p0(strD0).toString();
                    }
                    String str2 = server != null ? server : "";
                    StringBuilder sb = new StringBuilder();
                    if (c24.J(strBlankToNull)) {
                        strBlankToNull = "Server";
                    }
                    sb.append(strBlankToNull);
                    if (!c24.J(string)) {
                        sb.append(" [" + string + "]");
                    }
                    if (!c24.J(str2)) {
                        sb.append(" [" + str2 + "]");
                    }
                    String string2 = sb.toString();
                    xv1.e(string2, "toString(...)");
                    String strH = c11VarB0.h("data-iframe");
                    xv1.e(strH, "attr(...)");
                    String strDecodeIframeSrc = zaluknijProvider.decodeIframeSrc(strH);
                    if (c24.J(strDecodeIframeSrc)) {
                        strDecodeIframeSrc = strE;
                    }
                    server = new Video.Server(strE, string2, strDecodeIframeSrc);
                }
            }
            if (server != null) {
                arrayListU.add(server);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i3 < size2) {
            Object obj3 = arrayListU.get(i3);
            i3++;
            if (hashSet.add(((Video.Server) obj3).getId())) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Exception {
        C04701 c04701;
        String absoluteUrl;
        ZaluknijProvider zaluknijProvider;
        bx0 bx0Var;
        String absoluteUrl2;
        ZaluknijProvider zaluknijProvider2;
        String str2;
        String strH;
        if (qj0Var instanceof C04701) {
            c04701 = (C04701) qj0Var;
            int i = c04701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04701.label = i - Integer.MIN_VALUE;
            } else {
                c04701 = new C04701(qj0Var);
            }
        } else {
            c04701 = new C04701(qj0Var);
        }
        Object document = c04701.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04701.label;
        if (i2 == 0) {
            o56.d(document);
            absoluteUrl = toAbsoluteUrl(str);
            c04701.L$0 = this;
            c04701.L$1 = absoluteUrl;
            c04701.label = 1;
            document = getDocument(absoluteUrl, c04701);
            if (document != tk0Var) {
                zaluknijProvider = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            absoluteUrl = (String) c04701.L$1;
            zaluknijProvider = (ZaluknijProvider) c04701.L$0;
            o56.d(document);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c04701.L$1;
            zaluknijProvider2 = (ZaluknijProvider) c04701.L$0;
            o56.d(document);
        }
        bx0Var = (bx0) document;
        absoluteUrl2 = str2;
        zaluknijProvider = zaluknijProvider2;
        return zaluknijProvider.parseTvShow(bx0Var, absoluteUrl2);
        bx0Var = (bx0) document;
        c11 c11VarB0 = bx0Var.b0("#single-poster a[href*=\"/serial-online/\"]");
        if (c11VarB0 == null || (strH = c11VarB0.h("href")) == null) {
            absoluteUrl2 = absoluteUrl;
        } else {
            if (c24.w(strH, "/odcinek-", false)) {
                strH = null;
            }
            if (strH == null || (absoluteUrl2 = zaluknijProvider.toAbsoluteUrl(strH)) == null) {
                absoluteUrl2 = absoluteUrl;
            }
        }
        if (!xv1.a(absoluteUrl2, absoluteUrl)) {
            c04701.L$0 = zaluknijProvider;
            c04701.L$1 = absoluteUrl2;
            c04701.label = 2;
            document = zaluknijProvider.getDocument(absoluteUrl2, c04701);
            if (document != tk0Var) {
                zaluknijProvider2 = zaluknijProvider;
                str2 = absoluteUrl2;
                bx0Var = (bx0) document;
                absoluteUrl2 = str2;
                zaluknijProvider = zaluknijProvider2;
            }
            return tk0Var;
        }
        return zaluknijProvider.parseTvShow(bx0Var, absoluteUrl2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) throws Exception {
        C04711 c04711;
        ZaluknijProvider zaluknijProvider;
        if (qj0Var instanceof C04711) {
            c04711 = (C04711) qj0Var;
            int i2 = c04711.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04711.label = i2 - Integer.MIN_VALUE;
            } else {
                c04711 = new C04711(qj0Var);
            }
        } else {
            c04711 = new C04711(qj0Var);
        }
        Object document = c04711.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04711.label;
        if (i3 == 0) {
            o56.d(document);
            String strP = i <= 1 ? t00.p(getBaseUrl(), "/seriale-online/index") : cd2.m(i, getBaseUrl(), "/seriale-online/index?url=seriale-online%2Findex&page=");
            c04711.L$0 = this;
            c04711.label = 1;
            document = getDocument(strP, c04711);
            if (document == tk0Var) {
                return tk0Var;
            }
            zaluknijProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zaluknijProvider = (ZaluknijProvider) c04711.L$0;
            o56.d(document);
        }
        List<AppAdapter.Item> tiles = zaluknijProvider.parseTiles((c11) document);
        ArrayList arrayList = new ArrayList();
        for (Object obj : tiles) {
            if (obj instanceof TvShow) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            if (hashSet.add(((TvShow) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        Extractor.Companion companion = Extractor.Companion;
        String src = server.getSrc();
        if (c24.J(src)) {
            src = server.getId();
        }
        return companion.extract(src, server, qj0Var);
    }

    public final void init(Context context) {
        xv1.f(context, "context");
        webViewResolver = new WebViewResolver(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws Exception {
        C04721 c04721;
        ZaluknijProvider zaluknijProvider;
        ZaluknijProvider zaluknijProvider2;
        if (qj0Var instanceof C04721) {
            c04721 = (C04721) qj0Var;
            int i2 = c04721.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c04721.label = i2 - Integer.MIN_VALUE;
            } else {
                c04721 = new C04721(qj0Var);
            }
        } else {
            c04721 = new C04721(qj0Var);
        }
        Object document = c04721.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04721.label;
        if (i3 == 0) {
            o56.d(document);
            if (c24.J(str)) {
                return jc0.v(new Genre("/filmy-online/", "Filmy", null, 4, null), new Genre("/seriale-online/index", "Seriale", null, 4, null));
            }
            StringBuilder sb = new StringBuilder();
            ZaluknijProvider zaluknijProvider3 = INSTANCE;
            sb.append(zaluknijProvider3.getBaseUrl() + "/wyszukiwarka?phrase=" + zaluknijProvider3.encodeQuery(str));
            if (i > 1) {
                sb.append("&page=" + i);
            }
            String string = sb.toString();
            xv1.e(string, "toString(...)");
            c04721.L$0 = this;
            c04721.L$1 = this;
            c04721.label = 1;
            document = getDocument(string, c04721);
            if (document == tk0Var) {
                return tk0Var;
            }
            zaluknijProvider = this;
            zaluknijProvider2 = zaluknijProvider;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zaluknijProvider = (ZaluknijProvider) c04721.L$1;
            zaluknijProvider2 = (ZaluknijProvider) c04721.L$0;
            o56.d(document);
        }
        List<AppAdapter.Item> searchResults = zaluknijProvider.parseSearchResults((bx0) document);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : searchResults) {
            if (hashSet.add(zaluknijProvider2.itemKey((AppAdapter.Item) obj))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
