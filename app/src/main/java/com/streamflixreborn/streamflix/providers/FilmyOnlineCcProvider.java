package com.streamflixreborn.streamflix.providers;

import android.content.Context;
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
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bx0;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.d76;
import defpackage.df1;
import defpackage.dk3;
import defpackage.dm3;
import defpackage.e86;
import defpackage.go2;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.jw0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.lv1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mv1;
import defpackage.mx2;
import defpackage.o56;
import defpackage.oc0;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.q46;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.s66;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.u02;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wh3;
import defpackage.wl3;
import defpackage.x86;
import defpackage.xv1;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FilmyOnlineCcProvider implements Provider {
    public static final FilmyOnlineCcProvider INSTANCE;
    private static final int MAX_API_CLEARANCE_RETRIES = 2;
    private static final String TAG = "FilmyOnlineBypass";
    private static final String baseUrl;
    private static String bootstrapCsrfToken;
    private static final String language;
    private static final String logo;
    private static final String name;
    private static final go2 providerMutex;
    private static final FilmyOnlineCcService service;
    private static WebViewResolver webViewResolver;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface FilmyOnlineCcService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final FilmyOnlineCcService build() {
                r74 r74Var = new r74(21);
                r74Var.w(FilmyOnlineCcProvider.INSTANCE.getBaseUrl() + "/");
                tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$FilmyOnlineCcService$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        dk3 dk3Var = kg3Var.e;
                        String strCookieHeader = FilmyOnlineCfClearanceStore.INSTANCE.cookieHeader();
                        if (strCookieHeader == null || c24.J(strCookieHeader) || dk3Var.a("Cookie") != null) {
                            return kg3Var.b(dk3Var);
                        }
                        ck3 ck3VarB = dk3Var.b();
                        ck3VarB.d("Cookie", strCookieHeader);
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                r74Var.S = new ut2(tt2VarA);
                return (FilmyOnlineCcService) t00.j(JsoupConverterFactory.Companion, r74Var, FilmyOnlineCcService.class, "create(...)");
            }
        }

        @mg1
        Object getDocument(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("search")
        Object search(@me3("q") String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ParsedId {
        private final Integer primaryVideoId;
        private final int titleId;
        private final String titleSlug;
        private final String type;

        public ParsedId(String str, int i, Integer num, String str2) {
            xv1.f(str, "type");
            this.type = str;
            this.titleId = i;
            this.primaryVideoId = num;
            this.titleSlug = str2;
        }

        public static /* synthetic */ ParsedId copy$default(ParsedId parsedId, String str, int i, Integer num, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = parsedId.type;
            }
            if ((i2 & 2) != 0) {
                i = parsedId.titleId;
            }
            if ((i2 & 4) != 0) {
                num = parsedId.primaryVideoId;
            }
            if ((i2 & 8) != 0) {
                str2 = parsedId.titleSlug;
            }
            return parsedId.copy(str, i, num, str2);
        }

        public final String component1() {
            return this.type;
        }

        public final int component2() {
            return this.titleId;
        }

        public final Integer component3() {
            return this.primaryVideoId;
        }

        public final String component4() {
            return this.titleSlug;
        }

        public final ParsedId copy(String str, int i, Integer num, String str2) {
            xv1.f(str, "type");
            return new ParsedId(str, i, num, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedId)) {
                return false;
            }
            ParsedId parsedId = (ParsedId) obj;
            return xv1.a(this.type, parsedId.type) && this.titleId == parsedId.titleId && xv1.a(this.primaryVideoId, parsedId.primaryVideoId) && xv1.a(this.titleSlug, parsedId.titleSlug);
        }

        public final Integer getPrimaryVideoId() {
            return this.primaryVideoId;
        }

        public final int getTitleId() {
            return this.titleId;
        }

        public final String getTitleSlug() {
            return this.titleSlug;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int iE = cd2.e(this.titleId, this.type.hashCode() * 31, 31);
            Integer num = this.primaryVideoId;
            int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.titleSlug;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            String str = this.type;
            int i = this.titleId;
            Integer num = this.primaryVideoId;
            String str2 = this.titleSlug;
            StringBuilder sbM = sc0.m("ParsedId(type=", str, ", titleId=", ", primaryVideoId=", i);
            sbM.append(num);
            sbM.append(", titleSlug=");
            sbM.append(str2);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$bootstrapTitleItems$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass1 extends u02 implements df1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.df1
        public final Boolean invoke(tw1 tw1Var) {
            xv1.f(tw1Var, TranslateLanguage.ITALIAN);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$fetchApiJson$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$fetchApiJson$2", f = "FilmyOnlineCcProvider.kt", l = {886, 93, 98}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $referer;
        final /* synthetic */ String $url;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$url = str;
            this.$referer = str2;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$url, this.$referer, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super tw1> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0055  */
        /* JADX WARN: Code duplicated, block: B:23:0x0073 A[Catch: all -> 0x0078, TryCatch #4 {all -> 0x0078, blocks: (B:21:0x006f, B:23:0x0073, B:29:0x0081, B:31:0x0087, B:36:0x0094, B:38:0x0098, B:65:0x011e, B:66:0x0134), top: B:81:0x006f }] */
        /* JADX WARN: Code duplicated, block: B:26:0x007c  */
        /* JADX WARN: Code duplicated, block: B:28:0x007f  */
        /* JADX WARN: Code duplicated, block: B:31:0x0087 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #4 {all -> 0x0078, blocks: (B:21:0x006f, B:23:0x0073, B:29:0x0081, B:31:0x0087, B:36:0x0094, B:38:0x0098, B:65:0x011e, B:66:0x0134), top: B:81:0x006f }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0090  */
        /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: all -> 0x0078, TRY_ENTER, TryCatch #4 {all -> 0x0078, blocks: (B:21:0x006f, B:23:0x0073, B:29:0x0081, B:31:0x0087, B:36:0x0094, B:38:0x0098, B:65:0x011e, B:66:0x0134), top: B:81:0x006f }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:56:0x0105  */
        /* JADX WARN: Code duplicated, block: B:57:0x0109  */
        /* JADX WARN: Code duplicated, block: B:71:0x013b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00fc -> B:54:0x00fd). Please report as a decompilation issue!!! */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Exception {
            wh3 wh3Var;
            go2 go2Var;
            Throwable th;
            wh3 wh3Var2;
            Object obj2;
            Object objPromoteClearanceCookies$default;
            go2 go2Var2;
            ul3 ul3VarG;
            int i;
            wl3 wl3Var;
            String strQ;
            int i2;
            AnonymousClass2 anonymousClass2 = this;
            tk0 tk0Var = tk0.R;
            int i3 = anonymousClass2.label;
            if (i3 == 0) {
                o56.d(obj);
                wh3Var = new wh3();
                if (wh3Var.R > 2) {
                    throw new Exception("FilmyOnline API request failed after refreshing clearance");
                }
                ul3VarG = NetworkClient.INSTANCE.getDefault().b(FilmyOnlineCcProvider.INSTANCE.buildBrowserApiRequest(anonymousClass2.$url, anonymousClass2.$referer)).g();
                i = ul3VarG.U;
                wl3Var = ul3VarG.X;
                if (wl3Var != null) {
                    strQ = wl3Var.q();
                } else {
                    strQ = null;
                }
                if (strQ == null) {
                    strQ = "";
                }
                if (ul3VarG.f()) {
                    tw1 tw1Var = new tw1(strQ);
                    ul3VarG.close();
                    return tw1Var;
                }
                if (i == 403) {
                }
                throw new Exception("FilmyOnline API request failed: " + i);
            }
            if (i3 == 1) {
                go2 go2Var3 = (go2) anonymousClass2.L$1;
                wh3Var = (wh3) anonymousClass2.L$0;
                o56.d(obj);
                go2Var2 = go2Var3;
                wh3Var2 = wh3Var;
                go2Var = go2Var2;
                FilmyOnlineCcProvider filmyOnlineCcProvider = FilmyOnlineCcProvider.INSTANCE;
                WebViewResolver resolver = filmyOnlineCcProvider.getResolver();
                String baseUrl = filmyOnlineCcProvider.getBaseUrl();
                FilmyOnlineCcProvider$fetchApiJson$2$2$1 filmyOnlineCcProvider$fetchApiJson$2$2$1 = FilmyOnlineCcProvider$fetchApiJson$2$2$1.INSTANCE;
                anonymousClass2.L$0 = wh3Var2;
                anonymousClass2.L$1 = go2Var;
                anonymousClass2.label = 2;
                obj2 = WebViewResolver.get$default(resolver, baseUrl, null, filmyOnlineCcProvider$fetchApiJson$2$2$1, null, null, false, this, 58, null);
                anonymousClass2 = this;
                if (obj2 != tk0Var) {
                    go2Var = go2Var;
                    ((jo2) go2Var).e(null);
                    FilmyOnlineCcProvider filmyOnlineCcProvider2 = FilmyOnlineCcProvider.INSTANCE;
                    String baseUrl2 = filmyOnlineCcProvider2.getBaseUrl();
                    anonymousClass2.L$0 = wh3Var2;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.label = 3;
                    objPromoteClearanceCookies$default = FilmyOnlineCcProvider.promoteClearanceCookies$default(filmyOnlineCcProvider2, baseUrl2, 0L, anonymousClass2, 2, null);
                    if (objPromoteClearanceCookies$default != tk0Var) {
                        wh3Var = wh3Var2;
                        if (((Boolean) objPromoteClearanceCookies$default).booleanValue()) {
                            throw new Exception("FilmyOnline clearance cookie was not established");
                        }
                        anonymousClass2 = this;
                        if (wh3Var.R > 2) {
                            throw new Exception("FilmyOnline API request failed after refreshing clearance");
                        }
                        ul3VarG = NetworkClient.INSTANCE.getDefault().b(FilmyOnlineCcProvider.INSTANCE.buildBrowserApiRequest(anonymousClass2.$url, anonymousClass2.$referer)).g();
                        i = ul3VarG.U;
                        wl3Var = ul3VarG.X;
                        if (wl3Var != null) {
                            strQ = wl3Var.q();
                        } else {
                            strQ = null;
                        }
                        if (strQ == null) {
                            strQ = "";
                        }
                        if (ul3VarG.f()) {
                            tw1 tw1Var2 = new tw1(strQ);
                            ul3VarG.close();
                            return tw1Var2;
                        }
                        if (i == 403) {
                        }
                        throw new Exception("FilmyOnline API request failed: " + i);
                    }
                }
                return tk0Var;
            }
            if (i3 == 2) {
                go2Var = (go2) anonymousClass2.L$1;
                wh3 wh3Var3 = (wh3) anonymousClass2.L$0;
                try {
                    o56.d(obj);
                    wh3Var2 = wh3Var3;
                    obj2 = obj;
                    go2Var = go2Var;
                    ((jo2) go2Var).e(null);
                    FilmyOnlineCcProvider filmyOnlineCcProvider3 = FilmyOnlineCcProvider.INSTANCE;
                    String baseUrl3 = filmyOnlineCcProvider3.getBaseUrl();
                    anonymousClass2.L$0 = wh3Var2;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.label = 3;
                    objPromoteClearanceCookies$default = FilmyOnlineCcProvider.promoteClearanceCookies$default(filmyOnlineCcProvider3, baseUrl3, 0L, anonymousClass2, 2, null);
                    if (objPromoteClearanceCookies$default != tk0Var) {
                        wh3Var = wh3Var2;
                        if (((Boolean) objPromoteClearanceCookies$default).booleanValue()) {
                            throw new Exception("FilmyOnline clearance cookie was not established");
                        }
                        anonymousClass2 = this;
                        if (wh3Var.R > 2) {
                            throw new Exception("FilmyOnline API request failed after refreshing clearance");
                        }
                        ul3VarG = NetworkClient.INSTANCE.getDefault().b(FilmyOnlineCcProvider.INSTANCE.buildBrowserApiRequest(anonymousClass2.$url, anonymousClass2.$referer)).g();
                        i = ul3VarG.U;
                        wl3Var = ul3VarG.X;
                        if (wl3Var != null) {
                            strQ = wl3Var.q();
                        } else {
                            strQ = null;
                        }
                        if (strQ == null) {
                            strQ = "";
                        }
                        if (ul3VarG.f()) {
                            tw1 tw1Var3 = new tw1(strQ);
                            ul3VarG.close();
                            return tw1Var3;
                        }
                        if (i == 403) {
                        }
                        throw new Exception("FilmyOnline API request failed: " + i);
                    }
                    return tk0Var;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var).e(null);
                    throw th;
                }
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wh3 wh3Var4 = (wh3) anonymousClass2.L$0;
            o56.d(obj);
            wh3Var = wh3Var4;
            objPromoteClearanceCookies$default = obj;
            if (((Boolean) objPromoteClearanceCookies$default).booleanValue()) {
                throw new Exception("FilmyOnline clearance cookie was not established");
            }
            anonymousClass2 = this;
            if (wh3Var.R > 2) {
                throw new Exception("FilmyOnline API request failed after refreshing clearance");
            }
            try {
                ul3VarG = NetworkClient.INSTANCE.getDefault().b(FilmyOnlineCcProvider.INSTANCE.buildBrowserApiRequest(anonymousClass2.$url, anonymousClass2.$referer)).g();
                i = ul3VarG.U;
                wl3Var = ul3VarG.X;
                if (wl3Var != null) {
                    strQ = wl3Var.q();
                } else {
                    strQ = null;
                }
                if (strQ == null) {
                    strQ = "";
                }
                if (ul3VarG.f()) {
                    tw1 tw1Var4 = new tw1(strQ);
                    ul3VarG.close();
                    return tw1Var4;
                }
                if (i == 403 || (i2 = wh3Var.R) >= 2) {
                    throw new Exception("FilmyOnline API request failed: " + i);
                }
                wh3Var.R = i2 + 1;
                ul3VarG.close();
                go2 go2Var4 = FilmyOnlineCcProvider.providerMutex;
                anonymousClass2.L$0 = wh3Var;
                anonymousClass2.L$1 = go2Var4;
                anonymousClass2.label = 1;
                jo2 jo2Var = (jo2) go2Var4;
                Object objD = jo2Var.d(anonymousClass2);
                go2Var2 = jo2Var;
                if (objD != tk0Var) {
                    try {
                        try {
                            wh3Var2 = wh3Var;
                            go2Var = go2Var2;
                            FilmyOnlineCcProvider filmyOnlineCcProvider4 = FilmyOnlineCcProvider.INSTANCE;
                            WebViewResolver resolver2 = filmyOnlineCcProvider4.getResolver();
                            String baseUrl4 = filmyOnlineCcProvider4.getBaseUrl();
                            FilmyOnlineCcProvider$fetchApiJson$2$2$1 filmyOnlineCcProvider$fetchApiJson$2$2$2 = FilmyOnlineCcProvider$fetchApiJson$2$2$1.INSTANCE;
                            anonymousClass2.L$0 = wh3Var2;
                            anonymousClass2.L$1 = go2Var;
                            anonymousClass2.label = 2;
                            obj2 = WebViewResolver.get$default(resolver2, baseUrl4, null, filmyOnlineCcProvider$fetchApiJson$2$2$2, null, null, false, this, 58, null);
                            anonymousClass2 = this;
                            if (obj2 != tk0Var) {
                                go2Var = go2Var;
                                ((jo2) go2Var).e(null);
                                FilmyOnlineCcProvider filmyOnlineCcProvider5 = FilmyOnlineCcProvider.INSTANCE;
                                String baseUrl5 = filmyOnlineCcProvider5.getBaseUrl();
                                anonymousClass2.L$0 = wh3Var2;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.label = 3;
                                objPromoteClearanceCookies$default = FilmyOnlineCcProvider.promoteClearanceCookies$default(filmyOnlineCcProvider5, baseUrl5, 0L, anonymousClass2, 2, null);
                                if (objPromoteClearanceCookies$default != tk0Var) {
                                    wh3Var = wh3Var2;
                                    if (((Boolean) objPromoteClearanceCookies$default).booleanValue()) {
                                        throw new Exception("FilmyOnline clearance cookie was not established");
                                    }
                                    anonymousClass2 = this;
                                    if (wh3Var.R > 2) {
                                        throw new Exception("FilmyOnline API request failed after refreshing clearance");
                                    }
                                    ul3VarG = NetworkClient.INSTANCE.getDefault().b(FilmyOnlineCcProvider.INSTANCE.buildBrowserApiRequest(anonymousClass2.$url, anonymousClass2.$referer)).g();
                                    i = ul3VarG.U;
                                    wl3Var = ul3VarG.X;
                                    if (wl3Var != null) {
                                        strQ = wl3Var.q();
                                    } else {
                                        strQ = null;
                                    }
                                    if (strQ == null) {
                                        strQ = "";
                                    }
                                    if (ul3VarG.f()) {
                                        tw1 tw1Var5 = new tw1(strQ);
                                        ul3VarG.close();
                                        return tw1Var5;
                                    }
                                    if (i == 403) {
                                    }
                                    throw new Exception("FilmyOnline API request failed: " + i);
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            go2Var = go2Var;
                            ((jo2) go2Var).e(null);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return tk0Var;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    s66.a(ul3VarG, th5);
                    throw th6;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$fetchSeasonEpisodes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {753}, m = "fetchSeasonEpisodes")
    public static final class C01891 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01891(qj0<? super C01891> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.fetchSeasonEpisodes(0, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getChannelItems$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {326}, m = "getChannelItems")
    public static final class C01901 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01901(qj0<? super C01901> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getChannelItems(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getDocument$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {109, 886, 118, 123, 127, 129}, m = "getDocument")
    public static final class C01911 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01911(qj0<? super C01911> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getDocument(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {253}, m = "getEpisodesBySeason")
    public static final class C01921 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01921(qj0<? super C01921> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {266}, m = "getGenre")
    public static final class C01931 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C01931(qj0<? super C01931> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getGenre$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C01942 extends u02 implements df1 {
        final /* synthetic */ String $contentModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01942(String str) {
            super(1);
            this.$contentModel = str;
        }

        @Override // defpackage.df1
        public final Boolean invoke(tw1 tw1Var) {
            xv1.f(tw1Var, "channel");
            tw1 tw1VarT = tw1Var.t("config");
            return Boolean.valueOf(xv1.a(tw1VarT != null ? tw1VarT.w("contentModel", "") : null, this.$contentModel));
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {141}, m = "getHome")
    public static final class C01951 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01951(qj0<? super C01951> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {189}, m = "getMovie")
    public static final class C01961 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01961(qj0<? super C01961> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {172}, m = "getMovies")
    public static final class C01971 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01971(qj0<? super C01971> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getMovies$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C01982 extends u02 implements df1 {
        public static final C01982 INSTANCE = new C01982();

        public C01982() {
            super(1);
        }

        @Override // defpackage.df1
        public final Boolean invoke(tw1 tw1Var) {
            xv1.f(tw1Var, "channel");
            tw1 tw1VarT = tw1Var.t("config");
            return Boolean.valueOf(xv1.a(tw1VarT != null ? tw1VarT.w("contentModel", "") : null, "movie"));
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {295}, m = "getServers")
    public static final class C01991 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01991(qj0<? super C01991> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 219}, m = "getTvShow")
    public static final class C02001 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02001(qj0<? super C02001> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {180}, m = "getTvShows")
    public static final class C02011 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02011(qj0<? super C02011> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getTvShows$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C02022 extends u02 implements df1 {
        public static final C02022 INSTANCE = new C02022();

        public C02022() {
            super(1);
        }

        @Override // defpackage.df1
        public final Boolean invoke(tw1 tw1Var) {
            xv1.f(tw1Var, "channel");
            tw1 tw1VarT = tw1Var.t("config");
            return Boolean.valueOf(xv1.a(tw1VarT != null ? tw1VarT.w("contentModel", "") : null, "series"));
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$promoteClearanceCookies$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$promoteClearanceCookies$2", f = "FilmyOnlineCcProvider.kt", l = {444}, m = "invokeSuspend")
    public static final class C02032 extends v54 implements rf1 {
        final /* synthetic */ String $sourceUrl;
        final /* synthetic */ long $timeoutMs;
        long J$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02032(long j, String str, qj0<? super C02032> qj0Var) {
            super(2, qj0Var);
            this.$timeoutMs = j;
            this.$sourceUrl = str;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new C02032(this.$timeoutMs, this.$sourceUrl, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Boolean> qj0Var) {
            return ((C02032) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            long jCurrentTimeMillis;
            List listO;
            CookieManager cookieManager;
            int i;
            tk0 tk0Var = tk0.R;
            int i2 = this.label;
            if (i2 == 0) {
                o56.d(obj);
                CookieManager cookieManager2 = CookieManager.getInstance();
                jCurrentTimeMillis = System.currentTimeMillis() + this.$timeoutMs;
                String str = this.$sourceUrl;
                String strP = t00.p(str, "/");
                FilmyOnlineCcProvider filmyOnlineCcProvider = FilmyOnlineCcProvider.INSTANCE;
                listO = ic0.O(jc0.v(str, strP, filmyOnlineCcProvider.getBaseUrl(), t00.p(filmyOnlineCcProvider.getBaseUrl(), "/")));
                cookieManager = cookieManager2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = this.J$0;
                listO = (List) this.L$1;
                cookieManager = (CookieManager) this.L$0;
                o56.d(obj);
            }
            do {
                String str2 = null;
                if (System.currentTimeMillis() > jCurrentTimeMillis) {
                    FilmyOnlineCfClearanceStore.INSTANCE.update(null);
                    return Boolean.FALSE;
                }
                Iterator it = listO.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    String cookie = cookieManager.getCookie((String) it.next());
                    if (cookie == null || !c24.w(cookie, "cf_clearance=", false)) {
                        cookie = null;
                    }
                    if (cookie != null) {
                        str2 = cookie;
                        break;
                    }
                }
                if (str2 != null && !c24.J(str2) && c24.w(str2, "XSRF-TOKEN=", true) && c24.w(str2, "filmy_i_seriale_online_za_darmo_session=", true)) {
                    List listA0 = c24.a0(str2, new String[]{";"}, 0, 6);
                    ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
                    Iterator it2 = listA0.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(c24.p0((String) it2.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        if (!c24.J((String) obj2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj3 = arrayList2.get(i);
                        i++;
                        String strConcat = (String) obj3;
                        if (!c24.w(strConcat, "Path=", true)) {
                            strConcat = strConcat.concat("; Path=/");
                        }
                        Iterator it3 = listO.iterator();
                        while (it3.hasNext()) {
                            cookieManager.setCookie((String) it3.next(), strConcat);
                        }
                    }
                    cookieManager.flush();
                    FilmyOnlineCfClearanceStore.INSTANCE.update(str2);
                    return Boolean.TRUE;
                }
                this.L$0 = cookieManager;
                this.L$1 = listO;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
            } while (x86.a(200L, this) != tk0Var);
            return tk0Var;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$resolveTitleSlug$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {782}, m = "resolveTitleSlug")
    public static final class C02041 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02041(qj0<? super C02041> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.resolveTitleSlug(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider", f = "FilmyOnlineCcProvider.kt", l = {161}, m = "search")
    public static final class C02051 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02051(qj0<? super C02051> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilmyOnlineCcProvider.this.search(null, 0, this);
        }
    }

    static {
        FilmyOnlineCcProvider filmyOnlineCcProvider = new FilmyOnlineCcProvider();
        INSTANCE = filmyOnlineCcProvider;
        name = "FilmyOnline";
        baseUrl = "https://filmyonline.cc";
        logo = t00.p(filmyOnlineCcProvider.getBaseUrl(), "/favicon/icon-144x144.png?v=1703232212");
        language = TranslateLanguage.POLISH;
        providerMutex = new jo2();
        service = FilmyOnlineCcService.Companion.build();
    }

    private FilmyOnlineCcProvider() {
    }

    private final List<tw1> bootstrapChannelObjects(tw1 tw1Var) {
        tw1 tw1VarT;
        tw1 tw1VarT2;
        tw1 tw1VarT3;
        tw1 tw1VarT4 = tw1Var.t("loaders");
        return toJsonObjectList(orEmptyJsonArray((tw1VarT4 == null || (tw1VarT = tw1VarT4.t("channelPage")) == null || (tw1VarT2 = tw1VarT.t("channel")) == null || (tw1VarT3 = tw1VarT2.t("content")) == null) ? null : tw1VarT3.s("data")));
    }

    private final List<AppAdapter.Item> bootstrapTitleItems(tw1 tw1Var, df1 df1Var) {
        List<tw1> listBootstrapChannelObjects = bootstrapChannelObjects(tw1Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBootstrapChannelObjects) {
            if (((Boolean) df1Var.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            FilmyOnlineCcProvider filmyOnlineCcProvider = INSTANCE;
            tw1 tw1VarT = ((tw1) obj2).t("content");
            oc0.F(filmyOnlineCcProvider.toTitleItems(filmyOnlineCcProvider.orEmptyJsonArray(tw1VarT != null ? tw1VarT.s("data") : null)), arrayList2);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj3))) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    public static /* synthetic */ List bootstrapTitleItems$default(FilmyOnlineCcProvider filmyOnlineCcProvider, tw1 tw1Var, df1 df1Var, int i, Object obj) {
        if ((i & 2) != 0) {
            df1Var = AnonymousClass1.INSTANCE;
        }
        return filmyOnlineCcProvider.bootstrapTitleItems(tw1Var, df1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dk3 buildBrowserApiRequest(String str, String str2) {
        String strCurrentBrowserCookieHeader = currentBrowserCookieHeader();
        String strResolveXsrfToken = resolveXsrfToken(strCurrentBrowserCookieHeader);
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("Referer", str2);
        ck3Var.d("Accept", "application/json");
        ck3Var.d("Accept-Language", "it-IT,it;q=0.9,en-US;q=0.8,en;q=0.7");
        ck3Var.d("Sec-Fetch-Dest", "empty");
        ck3Var.d("Sec-Fetch-Mode", "cors");
        ck3Var.d("Sec-Fetch-Site", "same-origin");
        if (strCurrentBrowserCookieHeader != null && !c24.J(strCurrentBrowserCookieHeader)) {
            ck3Var.d("Cookie", strCurrentBrowserCookieHeader);
        }
        if (strResolveXsrfToken != null && !c24.J(strResolveXsrfToken)) {
            ck3Var.d("X-XSRF-TOKEN", strResolveXsrfToken);
        }
        return ck3Var.b();
    }

    public static /* synthetic */ dk3 buildBrowserApiRequest$default(FilmyOnlineCcProvider filmyOnlineCcProvider, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = t00.p(filmyOnlineCcProvider.getBaseUrl(), "/");
        }
        return filmyOnlineCcProvider.buildBrowserApiRequest(str, str2);
    }

    private final String buildEncodedId(String str, int i, Integer num, String str2) {
        String strValueOf = String.valueOf(i);
        String string = num != null ? num.toString() : null;
        if (string == null) {
            string = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return ic0.a0(jc0.v(str, strValueOf, string, str2), "|", null, null, null, 62);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildSeasonId(int i, String str, int i2) {
        return ic0.a0(jc0.v(String.valueOf(i), str, String.valueOf(i2)), "|", null, null, null, 62);
    }

    private final String buildSeasonUrl(int i, String str, int i2) {
        return cd2.m(i2, buildTitleUrl(i, str), "/season/");
    }

    private final String buildTitleUrl(int i, String str) {
        return getBaseUrl() + "/titles/" + i + "/" + str;
    }

    private final void cacheBootstrapCsrfToken(tw1 tw1Var) {
        String strW = tw1Var.w("csrf_token", "");
        xv1.c(strW);
        if (c24.J(strW)) {
            strW = null;
        }
        if (strW == null) {
            return;
        }
        bootstrapCsrfToken = strW;
    }

    private final List<tw1> collectChannelObjects(tw1 tw1Var) {
        ArrayList arrayList = new ArrayList();
        collectChannelObjects$walk$33(arrayList, tw1Var);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tw1 tw1Var2 = (tw1) obj;
            if (hashSet.add(tw1Var2.r(0, TranslateLanguage.INDONESIAN) + ":" + tw1Var2.w("name", ""))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void collectChannelObjects$walk$33(List<tw1> list, Object obj) {
        rw1 rw1VarS;
        int i = 0;
        if (!(obj instanceof tw1)) {
            if (obj instanceof rw1) {
                rw1 rw1Var = (rw1) obj;
                int size = rw1Var.R.size();
                while (i < size) {
                    collectChannelObjects$walk$33(list, rw1Var.h(i));
                    i++;
                }
                return;
            }
            return;
        }
        tw1 tw1Var = (tw1) obj;
        String strW = tw1Var.w("type", "");
        String strW2 = tw1Var.w("model_type", "");
        tw1 tw1VarT = tw1Var.t("content");
        if (tw1VarT != null && (rw1VarS = tw1VarT.s("data")) != null) {
            Iterable iterableH = q46.h(0, rw1VarS.R.size());
            if (!(iterableH instanceof Collection) || !((Collection) iterableH).isEmpty()) {
                Iterator it = iterableH.iterator();
                while (it.hasNext()) {
                    tw1 tw1VarJ = rw1VarS.j(((lv1) it).nextInt());
                    if (xv1.a(tw1VarJ != null ? tw1VarJ.w("model_type", "") : null, "title")) {
                        i = 1;
                        break;
                    }
                }
            }
        }
        if ((xv1.a(strW, "channel") || xv1.a(strW2, "channel")) && i != 0) {
            list.add(obj);
        }
        Iterator itN = tw1Var.n();
        while (itN.hasNext()) {
            collectChannelObjects$walk$33(list, tw1Var.o((String) itN.next()));
        }
    }

    private final List<tw1> collectTitleObjects(tw1 tw1Var) {
        ArrayList arrayList = new ArrayList();
        collectTitleObjects$walk(arrayList, tw1Var);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void collectTitleObjects$walk(List<tw1> list, Object obj) {
        if (obj instanceof tw1) {
            tw1 tw1Var = (tw1) obj;
            if (xv1.a(tw1Var.w("model_type", ""), "title")) {
                list.add(obj);
            }
            Iterator itN = tw1Var.n();
            while (itN.hasNext()) {
                collectTitleObjects$walk(list, tw1Var.o((String) itN.next()));
            }
            return;
        }
        if (obj instanceof rw1) {
            rw1 rw1Var = (rw1) obj;
            int size = rw1Var.R.size();
            for (int i = 0; i < size; i++) {
                collectTitleObjects$walk(list, rw1Var.h(i));
            }
        }
    }

    private final String currentBrowserCookieHeader() {
        String str;
        String strCookieHeader = FilmyOnlineCfClearanceStore.INSTANCE.cookieHeader();
        if (strCookieHeader != null && !c24.J(strCookieHeader)) {
            return strCookieHeader;
        }
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator it = jc0.v(getBaseUrl(), t00.p(getBaseUrl(), "/"), t00.p(getBaseUrl(), "/api/v1/")).iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            String cookie = cookieManager.getCookie((String) it.next());
            if (cookie != null && !c24.J(cookie)) {
                str = cookie;
            }
        } while (str == null);
        return str;
    }

    private final List<Category> extractHomeCategories(tw1 tw1Var) {
        rw1 rw1VarS;
        tw1 tw1VarT;
        List<tw1> jsonObjectList;
        Category category;
        rw1 rw1VarS2;
        tw1 tw1VarT2;
        tw1 tw1VarT3;
        tw1 tw1VarT4;
        tw1 tw1VarT5 = tw1Var.t("loaders");
        ArrayList arrayList = null;
        if (tw1VarT5 == null || (tw1VarT2 = tw1VarT5.t("channelPage")) == null || (tw1VarT3 = tw1VarT2.t("channel")) == null || (tw1VarT4 = tw1VarT3.t("content")) == null || (rw1VarS = tw1VarT4.s("data")) == null) {
            tw1 tw1VarT6 = tw1Var.t("channel");
            rw1VarS = (tw1VarT6 == null || (tw1VarT = tw1VarT6.t("content")) == null) ? null : tw1VarT.s("data");
        }
        j21 j21Var = j21.R;
        if (rw1VarS != null && (jsonObjectList = toJsonObjectList(rw1VarS)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (tw1 tw1Var2 : jsonObjectList) {
                tw1 tw1VarT7 = tw1Var2.t("content");
                List<AppAdapter.Item> titleItems = (tw1VarT7 == null || (rw1VarS2 = tw1VarT7.s("data")) == null) ? null : INSTANCE.toTitleItems(rw1VarS2);
                if (titleItems == null) {
                    titleItems = j21Var;
                }
                List listP0 = ic0.p0(titleItems, 20);
                if (listP0.isEmpty()) {
                    category = null;
                } else {
                    String strW = tw1Var2.w("name", "");
                    if (c24.J(strW)) {
                        strW = "FilmyOnline";
                    }
                    category = new Category(strW, listP0);
                }
                if (category != null) {
                    arrayList2.add(category);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? j21Var : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchApiJson(String str, String str2, qj0<? super tw1> qj0Var) {
        return l46.g(jw0.b, new AnonymousClass2(str, str2, null), qj0Var);
    }

    public static /* synthetic */ Object fetchApiJson$default(FilmyOnlineCcProvider filmyOnlineCcProvider, String str, String str2, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = t00.p(filmyOnlineCcProvider.getBaseUrl(), "/");
        }
        return filmyOnlineCcProvider.fetchApiJson(str, str2, qj0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchSeasonEpisodes(int i, String str, int i2, tw1 tw1Var, qj0<? super List<Episode>> qj0Var) throws Exception {
        C01891 c01891;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        rw1 rw1VarS;
        if (qj0Var instanceof C01891) {
            c01891 = (C01891) qj0Var;
            int i3 = c01891.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01891.label = i3 - Integer.MIN_VALUE;
            } else {
                c01891 = new C01891(qj0Var);
            }
        } else {
            c01891 = new C01891(qj0Var);
        }
        Object document = c01891.result;
        tk0 tk0Var = tk0.R;
        int i4 = c01891.label;
        if (i4 == 0) {
            o56.d(document);
            String strBuildSeasonUrl = buildSeasonUrl(i, str, i2);
            c01891.L$0 = this;
            c01891.L$1 = tw1Var;
            c01891.L$2 = this;
            c01891.label = 1;
            document = getDocument(strBuildSeasonUrl, c01891);
            if (document == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01891.L$2;
            tw1Var = (tw1) c01891.L$1;
            filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c01891.L$0;
            o56.d(document);
        }
        tw1 tw1VarT = filmyOnlineCcProvider.getBootstrapRoot((bx0) document).t("loaders");
        List<Episode> episodeItems = null;
        tw1 tw1VarT2 = tw1VarT != null ? tw1VarT.t("seasonPage") : null;
        List<Episode> list = j21.R;
        if (tw1VarT2 == null) {
            return list;
        }
        tw1 tw1VarT3 = tw1VarT2.t("season");
        String strW = tw1VarT3 != null ? tw1VarT3.w("poster", "") : null;
        if (strW == null) {
            strW = tw1Var.w("poster", "");
            xv1.c(strW);
            if (c24.J(strW)) {
                strW = null;
            }
        } else {
            if (c24.J(strW)) {
                strW = null;
            }
            if (strW == null) {
                strW = tw1Var.w("poster", "");
                xv1.c(strW);
                if (c24.J(strW)) {
                    strW = null;
                }
            }
        }
        tw1 tw1VarT4 = tw1VarT2.t("episodes");
        if (tw1VarT4 != null && (rw1VarS = tw1VarT4.s("data")) != null) {
            episodeItems = filmyOnlineCcProvider2.toEpisodeItems(rw1VarS, strW);
        }
        if (episodeItems != null) {
            list = episodeItems;
        }
        return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$fetchSeasonEpisodes$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
            }
        }, list);
    }

    private final Integer firstPlayableVideoId(tw1 tw1Var) {
        tw1 tw1VarT = tw1Var.t("primary_video");
        if (tw1VarT != null) {
            int iR = tw1VarT.r(0, TranslateLanguage.INDONESIAN);
            Integer numValueOf = Integer.valueOf(iR);
            if (iR <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return Integer.valueOf(numValueOf.intValue());
            }
        }
        rw1 rw1VarOrEmptyJsonArray = orEmptyJsonArray(tw1Var.s("videos"));
        int size = rw1VarOrEmptyJsonArray.R.size();
        for (int i = 0; i < size; i++) {
            tw1 tw1VarJ = rw1VarOrEmptyJsonArray.j(i);
            if (tw1VarJ != null && (k24.n(tw1VarJ.w("category", ""), "full") || k24.n(tw1VarJ.w("type", ""), "full"))) {
                int iR2 = tw1VarJ.r(0, TranslateLanguage.INDONESIAN);
                Integer numValueOf2 = Integer.valueOf(iR2);
                if (iR2 <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    return numValueOf2;
                }
            }
        }
        tw1 tw1VarJ2 = rw1VarOrEmptyJsonArray.j(0);
        if (tw1VarJ2 != null) {
            int iR3 = tw1VarJ2.r(0, TranslateLanguage.INDONESIAN);
            Integer numValueOf3 = Integer.valueOf(iR3);
            if (iR3 > 0) {
                return numValueOf3;
            }
        }
        return null;
    }

    private final tw1 getBootstrapRoot(bx0 bx0Var) throws Exception {
        String strV = bx0Var.V();
        xv1.c(strV);
        int iH = c24.H(strV, "window.bootstrapData =", 0, false, 6);
        if (iH == -1) {
            throw new Exception("Unable to find FilmyOnline bootstrap data");
        }
        int iG = c24.G(strV, '{', iH + 22, 4);
        if (iG == -1) {
            throw new Exception("Unable to find FilmyOnline bootstrap JSON start");
        }
        int length = strV.length();
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = iG; i2 < length; i2++) {
            char cCharAt = strV.charAt(i2);
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z = false;
                }
            } else if (cCharAt == '\"') {
                z = true;
            } else if (cCharAt == '{') {
                i++;
            } else if (cCharAt == '}' && (i = i - 1) == 0) {
                String strSubstring = strV.substring(iG, i2 + 1);
                xv1.e(strSubstring, "substring(...)");
                tw1 tw1Var = new tw1(strSubstring);
                INSTANCE.cacheBootstrapCsrfToken(tw1Var);
                return tw1Var;
            }
        }
        throw new Exception("Unable to extract FilmyOnline bootstrap JSON");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getChannelItems(String str, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws Exception {
        C01901 c01901;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        tw1 tw1VarT;
        tw1 tw1VarT2;
        tw1 tw1VarT3;
        rw1 rw1VarS;
        if (qj0Var instanceof C01901) {
            c01901 = (C01901) qj0Var;
            int i = c01901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01901.label = i - Integer.MIN_VALUE;
            } else {
                c01901 = new C01901(qj0Var);
            }
        } else {
            c01901 = new C01901(qj0Var);
        }
        Object document = c01901.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01901.label;
        if (i2 == 0) {
            o56.d(document);
            c01901.L$0 = this;
            c01901.L$1 = this;
            c01901.label = 1;
            document = getDocument(str, c01901);
            if (document == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01901.L$1;
            filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c01901.L$0;
            o56.d(document);
        }
        tw1 tw1VarT4 = filmyOnlineCcProvider.getBootstrapRoot((bx0) document).t("loaders");
        List<AppAdapter.Item> titleItems = (tw1VarT4 == null || (tw1VarT = tw1VarT4.t("channelPage")) == null || (tw1VarT2 = tw1VarT.t("channel")) == null || (tw1VarT3 = tw1VarT2.t("content")) == null || (rw1VarS = tw1VarT3.s("data")) == null) ? null : filmyOnlineCcProvider2.toTitleItems(rw1VarS);
        return titleItems == null ? j21.R : titleItems;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x004e A[PHI: r1 r2 r8 r14
  0x004e: PHI (r1v23 ??) = (r1v37 ??), (r1v38 ??) binds: [B:57:0x013d, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r2v18 com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider) = 
  (r2v15 com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider)
  (r2v21 com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider)
 binds: [B:57:0x013d, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r8v6 com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getDocument$1) = 
  (r8v4 com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getDocument$1)
  (r8v7 com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getDocument$1)
 binds: [B:57:0x013d, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r14v23 java.lang.String) = (r14v19 java.lang.String), (r14v27 java.lang.String) binds: [B:57:0x013d, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0 A[Catch: Exception -> 0x00c9, TryCatch #0 {Exception -> 0x00c9, blocks: (B:28:0x0097, B:35:0x00b0, B:38:0x00c0, B:39:0x00c7), top: B:76:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0152  */
    /* JADX WARN: Code duplicated, block: B:65:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x017d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$FilmyOnlineCcService] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v9 */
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
        C01911 c01911;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        jo2 jo2Var;
        ?? r2;
        go2 go2Var;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        bx0 bx0Var;
        String strV;
        C01911 c01912;
        Object obj;
        FilmyOnlineCcProvider filmyOnlineCcProvider3;
        ?? r3;
        String str2;
        Object objPromoteClearanceCookies$default;
        String str3;
        FilmyOnlineCcProvider filmyOnlineCcProvider4;
        ?? r1;
        ?? r4;
        String str4;
        FilmyOnlineCcProvider filmyOnlineCcProvider5;
        Throwable th;
        String str5;
        Object document;
        bx0 bx0Var2;
        String strV2;
        if (qj0Var instanceof C01911) {
            c01911 = (C01911) qj0Var;
            int i = c01911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01911.label = i - Integer.MIN_VALUE;
            } else {
                c01911 = new C01911(qj0Var);
            }
        } else {
            c01911 = new C01911(qj0Var);
        }
        C01911 c01913 = c01911;
        Object document2 = c01913.result;
        tk0 tk0Var = tk0.R;
        try {
            switch (c01913.label) {
                case 0:
                    o56.d(document2);
                    try {
                        FilmyOnlineCcService filmyOnlineCcService = service;
                        c01913.L$0 = this;
                        c01913.L$1 = str;
                        c01913.label = 1;
                        document2 = filmyOnlineCcService.getDocument(str, c01913);
                        if (document2 != tk0Var) {
                            filmyOnlineCcProvider = this;
                            str = str;
                            bx0Var = (bx0) document2;
                            strV = bx0Var.V();
                            xv1.c(strV);
                            if (filmyOnlineCcProvider.requiresClearance(strV)) {
                                throw new Exception("FilmyOnline Cloudflare challenge detected");
                            }
                            return bx0Var;
                        }
                    } catch (Exception unused) {
                        filmyOnlineCcProvider = this;
                        go2 go2Var2 = providerMutex;
                        c01913.L$0 = filmyOnlineCcProvider;
                        c01913.L$1 = str;
                        c01913.L$2 = go2Var2;
                        c01913.label = 2;
                        jo2Var = (jo2) go2Var2;
                        if (jo2Var.d(c01913) != tk0Var) {
                            r2 = str;
                            go2Var = jo2Var;
                            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
                            WebViewResolver resolver = INSTANCE.getResolver();
                            FilmyOnlineCcProvider$getDocument$html$1$1 filmyOnlineCcProvider$getDocument$html$1$1 = FilmyOnlineCcProvider$getDocument$html$1$1.INSTANCE;
                            c01913.L$0 = filmyOnlineCcProvider2;
                            c01913.L$1 = r2;
                            c01913.L$2 = go2Var;
                            c01913.label = 3;
                            c01912 = c01913;
                            obj = WebViewResolver.get$default(resolver, r2, null, filmyOnlineCcProvider$getDocument$html$1$1, null, null, false, c01912, 58, null);
                            if (obj != tk0Var) {
                                filmyOnlineCcProvider3 = filmyOnlineCcProvider2;
                                document2 = obj;
                                r3 = r2;
                                str = go2Var;
                                str2 = (String) document2;
                                ((jo2) str).e(null);
                                c01912.L$0 = filmyOnlineCcProvider3;
                                c01912.L$1 = r3;
                                c01912.L$2 = str2;
                                c01912.label = 4;
                                objPromoteClearanceCookies$default = promoteClearanceCookies$default(filmyOnlineCcProvider3, r3, 0L, c01912, 2, null);
                                if (objPromoteClearanceCookies$default != tk0Var) {
                                    document2 = objPromoteClearanceCookies$default;
                                    str3 = str2;
                                    ?? r12 = r3;
                                    filmyOnlineCcProvider4 = filmyOnlineCcProvider3;
                                    r1 = r12;
                                    if (!((Boolean) document2).booleanValue()) {
                                        throw new Exception("FilmyOnline clearance cookie was not established");
                                    }
                                    c01912.L$0 = filmyOnlineCcProvider4;
                                    c01912.L$1 = r1;
                                    c01912.L$2 = str3;
                                    c01912.label = 5;
                                    r4 = r1;
                                    if (x86.a(500L, c01912) != tk0Var) {
                                        str4 = str3;
                                        filmyOnlineCcProvider5 = filmyOnlineCcProvider4;
                                        try {
                                            ?? r5 = service;
                                            c01912.L$0 = str4;
                                            c01912.L$1 = filmyOnlineCcProvider5;
                                            c01912.L$2 = null;
                                            c01912.label = 6;
                                            document = r5.getDocument(r4, c01912);
                                            if (document != tk0Var) {
                                                str5 = str4;
                                                document2 = document;
                                                bx0Var2 = (bx0) document2;
                                                strV2 = bx0Var2.V();
                                                xv1.e(strV2, "outerHtml(...)");
                                                if (!filmyOnlineCcProvider5.requiresClearance(strV2)) {
                                                    return bx0Var2;
                                                }
                                                bx0 bx0VarB = mx2.b(str5, "");
                                                bx0VarB.L(INSTANCE.getBaseUrl());
                                                return bx0VarB;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str5 = str4;
                                            o56.a(th);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return tk0Var;
                case 1:
                    str = (String) c01913.L$1;
                    filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01913.L$0;
                    try {
                        o56.d(document2);
                        str = str;
                        bx0Var = (bx0) document2;
                        strV = bx0Var.V();
                        xv1.c(strV);
                        if (filmyOnlineCcProvider.requiresClearance(strV)) {
                            return bx0Var;
                        }
                        throw new Exception("FilmyOnline Cloudflare challenge detected");
                    } catch (Exception unused2) {
                        go2 go2Var3 = providerMutex;
                        c01913.L$0 = filmyOnlineCcProvider;
                        c01913.L$1 = str;
                        c01913.L$2 = go2Var3;
                        c01913.label = 2;
                        jo2Var = (jo2) go2Var3;
                        if (jo2Var.d(c01913) != tk0Var) {
                            r2 = str;
                            go2Var = jo2Var;
                            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
                            WebViewResolver resolver2 = INSTANCE.getResolver();
                            FilmyOnlineCcProvider$getDocument$html$1$1 filmyOnlineCcProvider$getDocument$html$1$2 = FilmyOnlineCcProvider$getDocument$html$1$1.INSTANCE;
                            c01913.L$0 = filmyOnlineCcProvider2;
                            c01913.L$1 = r2;
                            c01913.L$2 = go2Var;
                            c01913.label = 3;
                            c01912 = c01913;
                            obj = WebViewResolver.get$default(resolver2, r2, null, filmyOnlineCcProvider$getDocument$html$1$2, null, null, false, c01912, 58, null);
                            if (obj != tk0Var) {
                                filmyOnlineCcProvider3 = filmyOnlineCcProvider2;
                                document2 = obj;
                                r3 = r2;
                                str = go2Var;
                                str2 = (String) document2;
                                ((jo2) str).e(null);
                                c01912.L$0 = filmyOnlineCcProvider3;
                                c01912.L$1 = r3;
                                c01912.L$2 = str2;
                                c01912.label = 4;
                                objPromoteClearanceCookies$default = promoteClearanceCookies$default(filmyOnlineCcProvider3, r3, 0L, c01912, 2, null);
                                if (objPromoteClearanceCookies$default != tk0Var) {
                                    document2 = objPromoteClearanceCookies$default;
                                    str3 = str2;
                                    ?? r13 = r3;
                                    filmyOnlineCcProvider4 = filmyOnlineCcProvider3;
                                    r1 = r13;
                                    if (!((Boolean) document2).booleanValue()) {
                                        throw new Exception("FilmyOnline clearance cookie was not established");
                                    }
                                    c01912.L$0 = filmyOnlineCcProvider4;
                                    c01912.L$1 = r1;
                                    c01912.L$2 = str3;
                                    c01912.label = 5;
                                    r4 = r1;
                                    if (x86.a(500L, c01912) != tk0Var) {
                                        str4 = str3;
                                        filmyOnlineCcProvider5 = filmyOnlineCcProvider4;
                                        ?? r6 = service;
                                        c01912.L$0 = str4;
                                        c01912.L$1 = filmyOnlineCcProvider5;
                                        c01912.L$2 = null;
                                        c01912.label = 6;
                                        document = r6.getDocument(r4, c01912);
                                        if (document != tk0Var) {
                                            str5 = str4;
                                            document2 = document;
                                            bx0Var2 = (bx0) document2;
                                            strV2 = bx0Var2.V();
                                            xv1.e(strV2, "outerHtml(...)");
                                            if (!filmyOnlineCcProvider5.requiresClearance(strV2)) {
                                                return bx0Var2;
                                            }
                                            bx0 bx0VarB2 = mx2.b(str5, "");
                                            bx0VarB2.L(INSTANCE.getBaseUrl());
                                            return bx0VarB2;
                                        }
                                    }
                                }
                            }
                        }
                        return tk0Var;
                    }
                case 2:
                    go2 go2Var4 = (go2) c01913.L$2;
                    String str6 = (String) c01913.L$1;
                    FilmyOnlineCcProvider filmyOnlineCcProvider6 = (FilmyOnlineCcProvider) c01913.L$0;
                    o56.d(document2);
                    filmyOnlineCcProvider2 = filmyOnlineCcProvider6;
                    r2 = str6;
                    go2Var = go2Var4;
                    WebViewResolver resolver3 = INSTANCE.getResolver();
                    FilmyOnlineCcProvider$getDocument$html$1$1 filmyOnlineCcProvider$getDocument$html$1$3 = FilmyOnlineCcProvider$getDocument$html$1$1.INSTANCE;
                    c01913.L$0 = filmyOnlineCcProvider2;
                    c01913.L$1 = r2;
                    c01913.L$2 = go2Var;
                    c01913.label = 3;
                    c01912 = c01913;
                    obj = WebViewResolver.get$default(resolver3, r2, null, filmyOnlineCcProvider$getDocument$html$1$3, null, null, false, c01912, 58, null);
                    if (obj != tk0Var) {
                        filmyOnlineCcProvider3 = filmyOnlineCcProvider2;
                        document2 = obj;
                        r3 = r2;
                        str = go2Var;
                        str2 = (String) document2;
                        ((jo2) str).e(null);
                        c01912.L$0 = filmyOnlineCcProvider3;
                        c01912.L$1 = r3;
                        c01912.L$2 = str2;
                        c01912.label = 4;
                        objPromoteClearanceCookies$default = promoteClearanceCookies$default(filmyOnlineCcProvider3, r3, 0L, c01912, 2, null);
                        if (objPromoteClearanceCookies$default != tk0Var) {
                            document2 = objPromoteClearanceCookies$default;
                            str3 = str2;
                            ?? r14 = r3;
                            filmyOnlineCcProvider4 = filmyOnlineCcProvider3;
                            r1 = r14;
                            if (!((Boolean) document2).booleanValue()) {
                                throw new Exception("FilmyOnline clearance cookie was not established");
                            }
                            c01912.L$0 = filmyOnlineCcProvider4;
                            c01912.L$1 = r1;
                            c01912.L$2 = str3;
                            c01912.label = 5;
                            r4 = r1;
                            if (x86.a(500L, c01912) != tk0Var) {
                                str4 = str3;
                                filmyOnlineCcProvider5 = filmyOnlineCcProvider4;
                                ?? r7 = service;
                                c01912.L$0 = str4;
                                c01912.L$1 = filmyOnlineCcProvider5;
                                c01912.L$2 = null;
                                c01912.label = 6;
                                document = r7.getDocument(r4, c01912);
                                if (document != tk0Var) {
                                    str5 = str4;
                                    document2 = document;
                                    bx0Var2 = (bx0) document2;
                                    strV2 = bx0Var2.V();
                                    xv1.e(strV2, "outerHtml(...)");
                                    if (!filmyOnlineCcProvider5.requiresClearance(strV2)) {
                                        return bx0Var2;
                                    }
                                    bx0 bx0VarB3 = mx2.b(str5, "");
                                    bx0VarB3.L(INSTANCE.getBaseUrl());
                                    return bx0VarB3;
                                }
                            }
                        }
                    }
                    return tk0Var;
                case 3:
                    go2 go2Var5 = (go2) c01913.L$2;
                    String str7 = (String) c01913.L$1;
                    FilmyOnlineCcProvider filmyOnlineCcProvider7 = (FilmyOnlineCcProvider) c01913.L$0;
                    o56.d(document2);
                    r3 = str7;
                    filmyOnlineCcProvider3 = filmyOnlineCcProvider7;
                    c01912 = c01913;
                    str = go2Var5;
                    str2 = (String) document2;
                    ((jo2) str).e(null);
                    c01912.L$0 = filmyOnlineCcProvider3;
                    c01912.L$1 = r3;
                    c01912.L$2 = str2;
                    c01912.label = 4;
                    objPromoteClearanceCookies$default = promoteClearanceCookies$default(filmyOnlineCcProvider3, r3, 0L, c01912, 2, null);
                    if (objPromoteClearanceCookies$default != tk0Var) {
                        document2 = objPromoteClearanceCookies$default;
                        str3 = str2;
                        ?? r15 = r3;
                        filmyOnlineCcProvider4 = filmyOnlineCcProvider3;
                        r1 = r15;
                        if (!((Boolean) document2).booleanValue()) {
                            throw new Exception("FilmyOnline clearance cookie was not established");
                        }
                        c01912.L$0 = filmyOnlineCcProvider4;
                        c01912.L$1 = r1;
                        c01912.L$2 = str3;
                        c01912.label = 5;
                        r4 = r1;
                        if (x86.a(500L, c01912) != tk0Var) {
                            str4 = str3;
                            filmyOnlineCcProvider5 = filmyOnlineCcProvider4;
                            ?? r8 = service;
                            c01912.L$0 = str4;
                            c01912.L$1 = filmyOnlineCcProvider5;
                            c01912.L$2 = null;
                            c01912.label = 6;
                            document = r8.getDocument(r4, c01912);
                            if (document != tk0Var) {
                                str5 = str4;
                                document2 = document;
                                bx0Var2 = (bx0) document2;
                                strV2 = bx0Var2.V();
                                xv1.e(strV2, "outerHtml(...)");
                                if (!filmyOnlineCcProvider5.requiresClearance(strV2)) {
                                    return bx0Var2;
                                }
                                bx0 bx0VarB4 = mx2.b(str5, "");
                                bx0VarB4.L(INSTANCE.getBaseUrl());
                                return bx0VarB4;
                            }
                        }
                    }
                    return tk0Var;
                case 4:
                    str3 = (String) c01913.L$2;
                    String str8 = (String) c01913.L$1;
                    filmyOnlineCcProvider4 = (FilmyOnlineCcProvider) c01913.L$0;
                    o56.d(document2);
                    c01912 = c01913;
                    r1 = str8;
                    if (!((Boolean) document2).booleanValue()) {
                        throw new Exception("FilmyOnline clearance cookie was not established");
                    }
                    c01912.L$0 = filmyOnlineCcProvider4;
                    c01912.L$1 = r1;
                    c01912.L$2 = str3;
                    c01912.label = 5;
                    r4 = r1;
                    if (x86.a(500L, c01912) != tk0Var) {
                        str4 = str3;
                        filmyOnlineCcProvider5 = filmyOnlineCcProvider4;
                        ?? r9 = service;
                        c01912.L$0 = str4;
                        c01912.L$1 = filmyOnlineCcProvider5;
                        c01912.L$2 = null;
                        c01912.label = 6;
                        document = r9.getDocument(r4, c01912);
                        if (document != tk0Var) {
                            str5 = str4;
                            document2 = document;
                            bx0Var2 = (bx0) document2;
                            strV2 = bx0Var2.V();
                            xv1.e(strV2, "outerHtml(...)");
                            if (!filmyOnlineCcProvider5.requiresClearance(strV2)) {
                                return bx0Var2;
                            }
                            bx0 bx0VarB5 = mx2.b(str5, "");
                            bx0VarB5.L(INSTANCE.getBaseUrl());
                            return bx0VarB5;
                        }
                    }
                    return tk0Var;
                case 5:
                    str3 = (String) c01913.L$2;
                    String str9 = (String) c01913.L$1;
                    filmyOnlineCcProvider4 = (FilmyOnlineCcProvider) c01913.L$0;
                    o56.d(document2);
                    c01912 = c01913;
                    r4 = str9;
                    str4 = str3;
                    filmyOnlineCcProvider5 = filmyOnlineCcProvider4;
                    ?? r10 = service;
                    c01912.L$0 = str4;
                    c01912.L$1 = filmyOnlineCcProvider5;
                    c01912.L$2 = null;
                    c01912.label = 6;
                    document = r10.getDocument(r4, c01912);
                    if (document != tk0Var) {
                        str5 = str4;
                        document2 = document;
                        bx0Var2 = (bx0) document2;
                        strV2 = bx0Var2.V();
                        xv1.e(strV2, "outerHtml(...)");
                        if (!filmyOnlineCcProvider5.requiresClearance(strV2)) {
                            return bx0Var2;
                        }
                        bx0 bx0VarB6 = mx2.b(str5, "");
                        bx0VarB6.L(INSTANCE.getBaseUrl());
                        return bx0VarB6;
                    }
                    return tk0Var;
                case 6:
                    filmyOnlineCcProvider5 = (FilmyOnlineCcProvider) c01913.L$1;
                    str5 = (String) c01913.L$0;
                    try {
                        o56.d(document2);
                        bx0Var2 = (bx0) document2;
                        strV2 = bx0Var2.V();
                        xv1.e(strV2, "outerHtml(...)");
                        if (!filmyOnlineCcProvider5.requiresClearance(strV2)) {
                            return bx0Var2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        o56.a(th);
                    }
                    bx0 bx0VarB7 = mx2.b(str5, "");
                    bx0VarB7.L(INSTANCE.getBaseUrl());
                    return bx0VarB7;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            ((jo2) str).e(null);
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebViewResolver getResolver() {
        WebViewResolver webViewResolver2 = webViewResolver;
        if (webViewResolver2 != null) {
            return webViewResolver2;
        }
        WebViewResolver webViewResolver3 = new WebViewResolver(StreamFlixApp.INSTANCE.getInstance());
        webViewResolver = webViewResolver3;
        return webViewResolver3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isBrowserSessionReady(String str, String str2) {
        return c24.w(str, "window.bootstrapData =", false) && c24.w(str2, "cf_clearance=", true) && c24.w(str2, "XSRF-TOKEN=", true) && c24.w(str2, "filmy_i_seriale_online_za_darmo_session=", true);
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

    private final rw1 orEmptyJsonArray(rw1 rw1Var) {
        return rw1Var == null ? new rw1() : rw1Var;
    }

    private final ParsedId parseEncodedId(String str) {
        Integer numK;
        int iIntValue = 0;
        List listA0 = c24.a0(str, new String[]{"|"}, 0, 6);
        String str2 = (String) ic0.W(0, listA0);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) ic0.W(1, listA0);
        if (str3 != null && (numK = j24.k(str3)) != null) {
            iIntValue = numK.intValue();
        }
        String str4 = (String) ic0.W(2, listA0);
        String str5 = null;
        Integer numK2 = str4 != null ? j24.k(str4) : null;
        String str6 = (String) ic0.W(3, listA0);
        if (str6 != null && !c24.J(str6)) {
            str5 = str6;
        }
        return new ParsedId(str2, iIntValue, numK2, str5);
    }

    private final Integer parsedMovieId(String str) {
        return parseEncodedId(str).getPrimaryVideoId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object promoteClearanceCookies(String str, long j, qj0<? super Boolean> qj0Var) {
        return l46.g(jw0.b, new C02032(j, str, null), qj0Var);
    }

    public static /* synthetic */ Object promoteClearanceCookies$default(FilmyOnlineCcProvider filmyOnlineCcProvider, String str, long j, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 5000;
        }
        return filmyOnlineCcProvider.promoteClearanceCookies(str, j, qj0Var);
    }

    private final boolean requiresClearance(String str) {
        return c24.w(str, "cf-browser-verification", true) || c24.w(str, "Checking your browser", true) || c24.w(str, "Just a moment...", true) || (c24.w(str, "cloudflare", true) && !c24.w(str, "window.bootstrapData =", false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveTitleSlug(ParsedId parsedId, qj0<? super String> qj0Var) throws Exception {
        C02041 c02041;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        tw1 tw1VarT;
        tw1 tw1VarT2;
        tw1 tw1VarT3;
        tw1 tw1VarT4;
        String strW;
        tw1 tw1VarT5;
        tw1 tw1VarT6;
        String strW2;
        if (qj0Var instanceof C02041) {
            c02041 = (C02041) qj0Var;
            int i = c02041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02041.label = i - Integer.MIN_VALUE;
            } else {
                c02041 = new C02041(qj0Var);
            }
        } else {
            c02041 = new C02041(qj0Var);
        }
        Object document = c02041.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02041.label;
        String str = null;
        if (i2 == 0) {
            o56.d(document);
            String titleSlug = parsedId.getTitleSlug();
            if (titleSlug != null) {
                return titleSlug;
            }
            Integer primaryVideoId = parsedId.getPrimaryVideoId();
            if (primaryVideoId == null) {
                return null;
            }
            String strM = cd2.m(primaryVideoId.intValue(), getBaseUrl(), "/watch/");
            c02041.L$0 = this;
            c02041.L$1 = this;
            c02041.label = 1;
            document = getDocument(strM, c02041);
            if (document == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c02041.L$1;
            filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c02041.L$0;
            o56.d(document);
        }
        tw1 bootstrapRoot = filmyOnlineCcProvider.getBootstrapRoot((bx0) document);
        tw1 tw1VarT7 = bootstrapRoot.t("loaders");
        if (tw1VarT7 == null || (tw1VarT5 = tw1VarT7.t("watchPage")) == null || (tw1VarT6 = tw1VarT5.t("title")) == null || (strW2 = tw1VarT6.w("name", "")) == null) {
            tw1VarT = bootstrapRoot.t("loaders");
            if (tw1VarT != null && (tw1VarT2 = tw1VarT.t("watchPage")) != null && (tw1VarT3 = tw1VarT2.t("video")) != null && (tw1VarT4 = tw1VarT3.t("title")) != null && (strW = tw1VarT4.w("name", "")) != null && !c24.J(strW)) {
                str = strW;
            }
        } else {
            if (c24.J(strW2)) {
                strW2 = null;
            }
            if (strW2 != null) {
                str = strW2;
            } else {
                tw1VarT = bootstrapRoot.t("loaders");
                if (tw1VarT != null) {
                    str = strW;
                }
            }
        }
        return filmyOnlineCcProvider2.slugifyTitle(str);
    }

    private final String resolveXsrfToken(String str) {
        Object obj;
        Object objA;
        String str2 = null;
        if (str != null) {
            int i = 0;
            List listA0 = c24.a0(str, new String[]{";"}, 0, 6);
            ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
            Iterator it = listA0.iterator();
            while (it.hasNext()) {
                arrayList.add(c24.p0((String) it.next()).toString());
            }
            int size = arrayList.size();
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
            } while (!k24.u((String) obj, "XSRF-TOKEN=", true));
            String str3 = (String) obj;
            if (str3 != null) {
                String strF0 = c24.f0(str3, "=", "");
                boolean zJ = c24.J(strF0);
                String str4 = strF0;
                if (zJ) {
                    str4 = null;
                }
                if (str4 != null) {
                    try {
                        objA = URLDecoder.decode(str4, u80.a.name());
                    } catch (Throwable th) {
                        objA = o56.a(th);
                    }
                    Object obj2 = str4;
                    if (!(objA instanceof dm3)) {
                        obj2 = objA;
                    }
                    str2 = (String) obj2;
                }
            }
        }
        return str2 == null ? bootstrapCsrfToken : str2;
    }

    private final String slugifyTitle(String str) {
        if (str == null || c24.J(str)) {
            return null;
        }
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        xv1.e(strNormalize, "normalize(...)");
        Pattern patternCompile = Pattern.compile("\\p{Mn}+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strNormalize).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        String lowerCase = strReplaceAll.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        String strQ0 = c24.q0(cd2.r("[^a-z0-9]+", "compile(...)", k24.q(lowerCase, "&", " and ", false), "-", "replaceAll(...)"), '-');
        if (c24.J(strQ0)) {
            return null;
        }
        return strQ0;
    }

    private final List<Episode> toEpisodeItems(rw1 rw1Var, String str) {
        tw1 tw1VarT;
        mv1 mv1VarH = q46.h(0, rw1Var.R.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (it.hasNext()) {
            tw1 tw1VarJ = rw1Var.j(((lv1) it).nextInt());
            Episode episode = null;
            if (tw1VarJ != null && (tw1VarT = tw1VarJ.t("primary_video")) != null) {
                Integer numValueOf = Integer.valueOf(tw1VarT.r(0, TranslateLanguage.INDONESIAN));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    Integer numValueOf2 = Integer.valueOf(tw1VarJ.r(0, "episode_number"));
                    if (numValueOf2.intValue() <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        int iIntValue2 = numValueOf2.intValue();
                        String strValueOf = String.valueOf(iIntValue);
                        String strW = tw1VarJ.w("name", "");
                        if (c24.J(strW)) {
                            strW = cd2.l(iIntValue2, "Odcinek ");
                        }
                        String str2 = strW;
                        String strW2 = tw1VarJ.w("release_date", "");
                        xv1.c(strW2);
                        String str3 = !c24.J(strW2) ? strW2 : null;
                        String strW3 = tw1VarJ.w("poster", "");
                        xv1.c(strW3);
                        if (c24.J(strW3)) {
                            strW3 = null;
                        }
                        String str4 = strW3 == null ? str : strW3;
                        String strW4 = tw1VarJ.w("description", "");
                        xv1.c(strW4);
                        episode = new Episode(strValueOf, iIntValue2, str2, str3, str4, !c24.J(strW4) ? strW4 : null, null, null, 192, null);
                    }
                }
            }
            if (episode != null) {
                arrayList.add(episode);
            }
        }
        return arrayList;
    }

    private final List<Genre> toGenres(rw1 rw1Var) {
        mv1 mv1VarH = q46.h(0, rw1Var.R.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (it.hasNext()) {
            tw1 tw1VarJ = rw1Var.j(((lv1) it).nextInt());
            Genre genre = null;
            if (tw1VarJ != null) {
                String strW = tw1VarJ.w("name", "");
                if (!c24.J(strW)) {
                    String strW2 = tw1VarJ.w("display_name", "");
                    if (c24.J(strW2)) {
                        strW2 = tw1VarJ.w("name", "");
                    }
                    String str = strW2;
                    xv1.e(str, "ifBlank(...)");
                    genre = new Genre(strW, str, null, 4, null);
                }
            }
            if (genre != null) {
                arrayList.add(genre);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a A[PHI: r5
  0x009a: PHI (r5v8 java.lang.String) = (r5v7 java.lang.String), (r5v19 java.lang.String) binds: [B:27:0x0089, B:29:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    private final AppAdapter.Item toItem(tw1 tw1Var) {
        Integer numValueOf;
        String str;
        if (!xv1.a(tw1Var.w("model_type", ""), "title")) {
            return null;
        }
        Integer numValueOf2 = Integer.valueOf(tw1Var.r(0, TranslateLanguage.INDONESIAN));
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 == null) {
            return null;
        }
        int iIntValue = numValueOf2.intValue();
        tw1 tw1VarT = tw1Var.t("primary_video");
        String str2 = tw1Var.p("is_series", false) ? "tv" : "movie";
        if (tw1VarT != null) {
            numValueOf = Integer.valueOf(tw1VarT.r(0, TranslateLanguage.INDONESIAN));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        String strBuildEncodedId = buildEncodedId(str2, iIntValue, numValueOf, slugifyTitle(tw1Var.w("name", "")));
        String strW = tw1Var.w("name", "");
        String strW2 = tw1Var.w("description", "");
        xv1.c(strW2);
        String str3 = !c24.J(strW2) ? strW2 : null;
        String strW3 = tw1Var.w("release_date", "");
        xv1.c(strW3);
        if (c24.J(strW3)) {
            strW3 = null;
        }
        if (strW3 == null) {
            strW3 = tw1Var.w(TMDb3.Params.Key.YEAR, "");
            xv1.c(strW3);
            if (c24.J(strW3)) {
                str = null;
            } else {
                str = strW3;
            }
        } else {
            str = strW3;
        }
        String strW4 = tw1Var.w("poster", "");
        xv1.c(strW4);
        String str4 = !c24.J(strW4) ? strW4 : null;
        String strW5 = tw1Var.w("backdrop", "");
        xv1.c(strW5);
        String str5 = !c24.J(strW5) ? strW5 : null;
        Double dValueOf = Double.valueOf(tw1Var.q("rating", Double.NaN));
        Double d = dValueOf.doubleValue() > 0.0d ? dValueOf : null;
        Integer numValueOf3 = Integer.valueOf(tw1Var.r(0, "runtime"));
        Integer num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
        if (tw1Var.p("is_series", false)) {
            xv1.c(strW);
            return new TvShow(strBuildEncodedId, strW, str3, str, num, null, null, d, str4, str5, null, null, null, null, null, null, null, false, 261216, null);
        }
        xv1.c(strW);
        return new Movie(strBuildEncodedId, strW, str3, str, num, null, null, d, str4, str5, null, null, null, null, null, null, false, 130144, null);
    }

    private final List<tw1> toJsonObjectList(rw1 rw1Var) {
        mv1 mv1VarH = q46.h(0, rw1Var.R.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (it.hasNext()) {
            tw1 tw1VarJ = rw1Var.j(((lv1) it).nextInt());
            if (tw1VarJ != null) {
                arrayList.add(tw1VarJ);
            }
        }
        return arrayList;
    }

    private final List<Show> toRecommendationItems(rw1 rw1Var) {
        tw1 tw1VarT;
        if (rw1Var == null) {
            return j21.R;
        }
        ArrayList arrayList = new ArrayList();
        int size = rw1Var.R.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            tw1 tw1VarJ = rw1Var.j(i2);
            if (tw1VarJ != null && (tw1VarT = tw1VarJ.t("title")) != null) {
                AppAdapter.Item item = toItem(tw1VarT);
                if (item instanceof Movie) {
                    arrayList.add(item);
                } else if (item instanceof TvShow) {
                    arrayList.add(item);
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final List<tw1> toSeasonObjects(rw1 rw1Var) {
        mv1 mv1VarH = q46.h(0, rw1Var.R.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (it.hasNext()) {
            tw1 tw1VarJ = rw1Var.j(((lv1) it).nextInt());
            if (tw1VarJ != null) {
                arrayList.add(tw1VarJ);
            }
        }
        return arrayList;
    }

    private final List<AppAdapter.Item> toTitleItems(rw1 rw1Var) {
        int i = 0;
        mv1 mv1VarH = q46.h(0, rw1Var.R.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (it.hasNext()) {
            tw1 tw1VarJ = rw1Var.j(((lv1) it).nextInt());
            AppAdapter.Item item = tw1VarJ != null ? INSTANCE.toItem(tw1VarJ) : null;
            if (item != null) {
                arrayList.add(item);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(itemKey((AppAdapter.Item) obj))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C01921 c01921;
        Integer numK;
        Integer numK2;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        rw1 rw1VarS;
        if (qj0Var instanceof C01921) {
            c01921 = (C01921) qj0Var;
            int i = c01921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01921.label = i - Integer.MIN_VALUE;
            } else {
                c01921 = new C01921(qj0Var);
            }
        } else {
            c01921 = new C01921(qj0Var);
        }
        C01921 c01922 = c01921;
        Object objFetchApiJson$default = c01922.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01922.label;
        if (i2 == 0) {
            o56.d(objFetchApiJson$default);
            List listA0 = c24.a0(str, new String[]{"|"}, 0, 6);
            if (listA0.size() >= 3 && (numK = j24.k((String) listA0.get(0))) != null) {
                int iIntValue = numK.intValue();
                String str2 = (String) ic0.W(2, listA0);
                if (str2 != null && (numK2 = j24.k(str2)) != null) {
                    int iIntValue2 = numK2.intValue();
                    String str3 = getBaseUrl() + "/api/v1/titles/" + iIntValue + "/seasons/" + iIntValue2 + "?loader=seasonPage";
                    c01922.L$0 = this;
                    c01922.label = 1;
                    objFetchApiJson$default = fetchApiJson$default(this, str3, null, c01922, 2, null);
                    if (objFetchApiJson$default == tk0Var) {
                        return tk0Var;
                    }
                    filmyOnlineCcProvider = this;
                }
            }
            return j21.R;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01922.L$0;
        o56.d(objFetchApiJson$default);
        tw1 tw1Var = (tw1) objFetchApiJson$default;
        tw1 tw1VarT = tw1Var.t("title");
        if (tw1VarT != null) {
            tw1 tw1VarT2 = tw1Var.t("episodes");
            List<Episode> episodeItems = null;
            episodeItems = null;
            if (tw1VarT2 != null && (rw1VarS = tw1VarT2.s("data")) != null) {
                String strW = tw1VarT.w("poster", "");
                xv1.c(strW);
                episodeItems = filmyOnlineCcProvider.toEpisodeItems(rw1VarS, c24.J(strW) ? null : strW);
            }
            if (episodeItems != null) {
                return episodeItems;
            }
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) throws Exception {
        C01931 c01931;
        String str2;
        String str3;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        if (qj0Var instanceof C01931) {
            c01931 = (C01931) qj0Var;
            int i2 = c01931.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01931.label = i2 - Integer.MIN_VALUE;
            } else {
                c01931 = new C01931(qj0Var);
            }
        } else {
            c01931 = new C01931(qj0Var);
        }
        Object obj = c01931.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01931.label;
        if (i3 == 0) {
            o56.d(obj);
            String str4 = xv1.a(str, "/series") ? "Seriale" : "Filmy";
            String baseUrl2 = getBaseUrl();
            c01931.L$0 = this;
            c01931.L$1 = str;
            c01931.L$2 = str4;
            c01931.L$3 = this;
            c01931.label = 1;
            Object document = getDocument(baseUrl2, c01931);
            if (document == tk0Var) {
                return tk0Var;
            }
            str2 = str;
            str3 = str4;
            filmyOnlineCcProvider = this;
            obj = document;
            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01931.L$3;
            str3 = (String) c01931.L$2;
            str2 = (String) c01931.L$1;
            filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c01931.L$0;
            o56.d(obj);
        }
        tw1 bootstrapRoot = filmyOnlineCcProvider.getBootstrapRoot((bx0) obj);
        filmyOnlineCcProvider2.cacheBootstrapCsrfToken(bootstrapRoot);
        List<AppAdapter.Item> listBootstrapTitleItems = filmyOnlineCcProvider2.bootstrapTitleItems(bootstrapRoot, new C01942(xv1.a(str2, "/series") ? "series" : "movie"));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listBootstrapTitleItems) {
            if (obj2 instanceof Show) {
                arrayList.add(obj2);
            }
        }
        return new Genre(str2, str3, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C01951 c01951;
        Object objA;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        if (qj0Var instanceof C01951) {
            c01951 = (C01951) qj0Var;
            int i = c01951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01951.label = i - Integer.MIN_VALUE;
            } else {
                c01951 = new C01951(qj0Var);
            }
        } else {
            c01951 = new C01951(qj0Var);
        }
        Object document = c01951.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01951.label;
        try {
            if (i2 == 0) {
                o56.d(document);
                String baseUrl2 = getBaseUrl();
                c01951.L$0 = this;
                c01951.L$1 = this;
                c01951.label = 1;
                document = getDocument(baseUrl2, c01951);
                if (document == tk0Var) {
                    return tk0Var;
                }
                filmyOnlineCcProvider = this;
                filmyOnlineCcProvider2 = filmyOnlineCcProvider;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c01951.L$1;
                filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01951.L$0;
                o56.d(document);
            }
            tw1 bootstrapRoot = filmyOnlineCcProvider2.getBootstrapRoot((bx0) document);
            filmyOnlineCcProvider.cacheBootstrapCsrfToken(bootstrapRoot);
            objA = filmyOnlineCcProvider.extractHomeCategories(bootstrapRoot);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        boolean z = objA instanceof dm3;
        Object obj = j21.R;
        if (z) {
            objA = obj;
        }
        List list = (List) objA;
        return !list.isEmpty() ? list : obj;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        C01961 c01961;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        ParsedId parsedId;
        if (qj0Var instanceof C01961) {
            c01961 = (C01961) qj0Var;
            int i = c01961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01961.label = i - Integer.MIN_VALUE;
            } else {
                c01961 = new C01961(qj0Var);
            }
        } else {
            c01961 = new C01961(qj0Var);
        }
        C01961 c01962 = c01961;
        Object objFetchApiJson$default = c01962.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01962.label;
        if (i2 == 0) {
            o56.d(objFetchApiJson$default);
            ParsedId encodedId = parseEncodedId(str);
            String str2 = getBaseUrl() + "/api/v1/titles/" + encodedId.getTitleId() + "?loader=titlePage";
            c01962.L$0 = this;
            c01962.L$1 = encodedId;
            c01962.label = 1;
            objFetchApiJson$default = fetchApiJson$default(this, str2, null, c01962, 2, null);
            if (objFetchApiJson$default == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
            parsedId = encodedId;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            parsedId = (ParsedId) c01962.L$1;
            FilmyOnlineCcProvider filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c01962.L$0;
            o56.d(objFetchApiJson$default);
            filmyOnlineCcProvider = filmyOnlineCcProvider2;
        }
        tw1 tw1VarT = ((tw1) objFetchApiJson$default).t("title");
        if (tw1VarT == null) {
            throw new Exception("Unable to load FilmyOnline movie");
        }
        AppAdapter.Item item = filmyOnlineCcProvider.toItem(tw1VarT);
        Movie movie = item instanceof Movie ? (Movie) item : null;
        if (movie != null) {
            int titleId = parsedId.getTitleId();
            Integer primaryVideoId = parsedId.getPrimaryVideoId();
            if (primaryVideoId == null) {
                primaryVideoId = filmyOnlineCcProvider.firstPlayableVideoId(tw1VarT);
            }
            String titleSlug = parsedId.getTitleSlug();
            if (titleSlug == null) {
                titleSlug = filmyOnlineCcProvider.slugifyTitle(tw1VarT.w("name", ""));
            }
            Movie movieCopy$default = Movie.copy$default(movie, filmyOnlineCcProvider.buildEncodedId("movie", titleId, primaryVideoId, titleSlug), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 65534, null);
            if (movieCopy$default != null) {
                return movieCopy$default;
            }
        }
        throw new Exception("Unable to build FilmyOnline movie");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) throws Exception {
        C01971 c01971;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        if (qj0Var instanceof C01971) {
            c01971 = (C01971) qj0Var;
            int i2 = c01971.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01971.label = i2 - Integer.MIN_VALUE;
            } else {
                c01971 = new C01971(qj0Var);
            }
        } else {
            c01971 = new C01971(qj0Var);
        }
        Object document = c01971.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01971.label;
        if (i3 == 0) {
            o56.d(document);
            String baseUrl2 = getBaseUrl();
            c01971.L$0 = this;
            c01971.L$1 = this;
            c01971.label = 1;
            document = getDocument(baseUrl2, c01971);
            if (document == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c01971.L$1;
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01971.L$0;
            o56.d(document);
        }
        tw1 bootstrapRoot = filmyOnlineCcProvider2.getBootstrapRoot((bx0) document);
        filmyOnlineCcProvider.cacheBootstrapCsrfToken(bootstrapRoot);
        List<AppAdapter.Item> listBootstrapTitleItems = filmyOnlineCcProvider.bootstrapTitleItems(bootstrapRoot, C01982.INSTANCE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBootstrapTitleItems) {
            if (obj instanceof Movie) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        return new People(str, str, null, null, null, null, null, j21.R, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C01991 c01991;
        Integer numK;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        tw1 tw1VarT;
        String strW;
        String str2;
        if (qj0Var instanceof C01991) {
            c01991 = (C01991) qj0Var;
            int i = c01991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01991.label = i - Integer.MIN_VALUE;
            } else {
                c01991 = new C01991(qj0Var);
            }
        } else {
            c01991 = new C01991(qj0Var);
        }
        C01991 c01992 = c01991;
        Object objFetchApiJson$default = c01992.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01992.label;
        if (i2 == 0) {
            o56.d(objFetchApiJson$default);
            if (type instanceof Video.Type.Movie) {
                numK = parseEncodedId(str).getPrimaryVideoId();
            } else {
                if (!(type instanceof Video.Type.Episode)) {
                    throw new ke0();
                }
                numK = j24.k(str);
            }
            if (numK == null) {
                return j21.R;
            }
            String strM = cd2.m(numK.intValue(), getBaseUrl(), "/api/v1/watch/");
            c01992.L$0 = this;
            c01992.label = 1;
            objFetchApiJson$default = fetchApiJson$default(this, strM, null, c01992, 2, null);
            if (objFetchApiJson$default == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c01992.L$0;
            o56.d(objFetchApiJson$default);
        }
        tw1 tw1Var = (tw1) objFetchApiJson$default;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        rw1 rw1VarOrEmptyJsonArray = filmyOnlineCcProvider.orEmptyJsonArray(tw1Var.s("videos"));
        int size = rw1VarOrEmptyJsonArray.R.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            tw1 tw1VarJ = rw1VarOrEmptyJsonArray.j(i3);
            if (tw1VarJ != null) {
                String strW2 = tw1VarJ.w("src", "");
                xv1.c(strW2);
                if (!c24.J(strW2)) {
                    StringBuilder sb = new StringBuilder();
                    String strW3 = tw1VarJ.w("quality", "");
                    String upperCase = (c24.J(strW3) ? "default" : strW3).toUpperCase(Locale.ROOT);
                    xv1.e(upperCase, "toUpperCase(...)");
                    sb.append(upperCase);
                    String strW4 = tw1VarJ.w(TMDb3.Params.Key.LANGUAGE, "");
                    xv1.c(strW4);
                    str2 = c24.J(strW4) ? null : strW4;
                    if (str2 != null) {
                        sb.append(" [" + str2 + "]");
                    }
                    String string = sb.toString();
                    xv1.e(string, "toString(...)");
                    linkedHashMap.putIfAbsent(strW2, new Video.Server(strW2, string, strW2));
                }
            }
            i3++;
        }
        if (linkedHashMap.isEmpty() && (tw1VarT = tw1Var.t("video")) != null && (strW = tw1VarT.w("src", "")) != null) {
            str2 = c24.J(strW) ? null : strW;
            if (str2 != null) {
                linkedHashMap.put(str2, new Video.Server(str2, "default", str2));
            }
        }
        Collection collectionValues = linkedHashMap.values();
        xv1.e(collectionValues, "<get-values>(...)");
        return ic0.w0(collectionValues);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x011a  */
    /* JADX WARN: Code duplicated, block: B:56:0x014e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) throws Exception {
        C02001 c02001;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        ParsedId parsedId;
        tw1 tw1VarT;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        ParsedId parsedId2;
        tw1 tw1Var;
        List<tw1> list;
        rw1 rw1VarS;
        TvShow tvShow;
        String titleSlug;
        TvShow tvShowCopy$default;
        if (qj0Var instanceof C02001) {
            c02001 = (C02001) qj0Var;
            int i = c02001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02001.label = i - Integer.MIN_VALUE;
            } else {
                c02001 = new C02001(qj0Var);
            }
        } else {
            c02001 = new C02001(qj0Var);
        }
        C02001 c02002 = c02001;
        Object objFetchApiJson$default = c02002.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02002.label;
        if (i2 == 0) {
            o56.d(objFetchApiJson$default);
            ParsedId encodedId = parseEncodedId(str);
            String str2 = getBaseUrl() + "/api/v1/titles/" + encodedId.getTitleId() + "?loader=titlePage";
            c02002.L$0 = this;
            c02002.L$1 = encodedId;
            c02002.label = 1;
            objFetchApiJson$default = fetchApiJson$default(this, str2, null, c02002, 2, null);
            if (objFetchApiJson$default != tk0Var) {
                filmyOnlineCcProvider = this;
                parsedId = encodedId;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            ParsedId parsedId3 = (ParsedId) c02002.L$1;
            FilmyOnlineCcProvider filmyOnlineCcProvider3 = (FilmyOnlineCcProvider) c02002.L$0;
            o56.d(objFetchApiJson$default);
            parsedId = parsedId3;
            filmyOnlineCcProvider = filmyOnlineCcProvider3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tw1Var = (tw1) c02002.L$2;
            parsedId2 = (ParsedId) c02002.L$1;
            filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c02002.L$0;
            o56.d(objFetchApiJson$default);
        }
        list = (List) objFetchApiJson$default;
        tw1VarT = tw1Var;
        filmyOnlineCcProvider = filmyOnlineCcProvider2;
        parsedId = parsedId2;
        AppAdapter.Item item = filmyOnlineCcProvider.toItem(tw1VarT);
        tvShow = item instanceof TvShow ? (TvShow) item : null;
        if (tvShow != null) {
            int titleId = parsedId.getTitleId();
            Integer primaryVideoId = parsedId.getPrimaryVideoId();
            titleSlug = parsedId.getTitleSlug();
            if (titleSlug == null) {
                titleSlug = filmyOnlineCcProvider.slugifyTitle(tw1VarT.w("name", ""));
            }
            tvShowCopy$default = TvShow.copy$default(tvShow, filmyOnlineCcProvider.buildEncodedId("tv", titleId, primaryVideoId, titleSlug), null, null, null, null, null, null, null, null, null, null, list, null, null, null, null, false, 129022, null);
            if (tvShowCopy$default != null) {
                return tvShowCopy$default;
            }
        }
        throw new Exception("Unable to build FilmyOnline show");
        tw1 tw1Var2 = (tw1) objFetchApiJson$default;
        tw1VarT = tw1Var2.t("title");
        if (tw1VarT == null) {
            throw new Exception("Missing title data");
        }
        String titleSlug2 = parsedId.getTitleSlug();
        String str3 = (titleSlug2 == null && (titleSlug2 = filmyOnlineCcProvider.slugifyTitle(tw1VarT.w("name", ""))) == null) ? "" : titleSlug2;
        tw1 tw1VarT2 = tw1Var2.t("seasons");
        List<tw1> seasonObjects = (tw1VarT2 == null || (rw1VarS = tw1VarT2.s("data")) == null) ? null : filmyOnlineCcProvider.toSeasonObjects(rw1VarS);
        j21 j21Var = j21.R;
        if (seasonObjects == null) {
            seasonObjects = j21Var;
        }
        List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getTvShow$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((tw1) t).r(0, "number")), Integer.valueOf(((tw1) t2).r(0, "number")));
            }
        }, seasonObjects);
        if (!listO0.isEmpty()) {
            FilmyOnlineCcProvider$getTvShow$seasons$2$1 filmyOnlineCcProvider$getTvShow$seasons$2$1 = new FilmyOnlineCcProvider$getTvShow$seasons$2$1(listO0, parsedId, str3, tw1VarT, null);
            c02002.L$0 = filmyOnlineCcProvider;
            c02002.L$1 = parsedId;
            c02002.L$2 = tw1VarT;
            c02002.label = 2;
            objFetchApiJson$default = e86.b(filmyOnlineCcProvider$getTvShow$seasons$2$1, c02002);
            if (objFetchApiJson$default != tk0Var) {
                filmyOnlineCcProvider2 = filmyOnlineCcProvider;
                parsedId2 = parsedId;
                tw1Var = tw1VarT;
                list = (List) objFetchApiJson$default;
                tw1VarT = tw1Var;
                filmyOnlineCcProvider = filmyOnlineCcProvider2;
                parsedId = parsedId2;
            }
            return tk0Var;
        }
        list = j21Var;
        AppAdapter.Item item2 = filmyOnlineCcProvider.toItem(tw1VarT);
        tvShow = item2 instanceof TvShow ? (TvShow) item2 : null;
        if (tvShow != null) {
            int titleId2 = parsedId.getTitleId();
            Integer primaryVideoId2 = parsedId.getPrimaryVideoId();
            titleSlug = parsedId.getTitleSlug();
            if (titleSlug == null) {
                titleSlug = filmyOnlineCcProvider.slugifyTitle(tw1VarT.w("name", ""));
            }
            tvShowCopy$default = TvShow.copy$default(tvShow, filmyOnlineCcProvider.buildEncodedId("tv", titleId2, primaryVideoId2, titleSlug), null, null, null, null, null, null, null, null, null, null, list, null, null, null, null, false, 129022, null);
            if (tvShowCopy$default != null) {
                return tvShowCopy$default;
            }
        }
        throw new Exception("Unable to build FilmyOnline show");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) throws Exception {
        C02011 c02011;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        FilmyOnlineCcProvider filmyOnlineCcProvider2;
        if (qj0Var instanceof C02011) {
            c02011 = (C02011) qj0Var;
            int i2 = c02011.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02011.label = i2 - Integer.MIN_VALUE;
            } else {
                c02011 = new C02011(qj0Var);
            }
        } else {
            c02011 = new C02011(qj0Var);
        }
        Object document = c02011.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02011.label;
        if (i3 == 0) {
            o56.d(document);
            String baseUrl2 = getBaseUrl();
            c02011.L$0 = this;
            c02011.L$1 = this;
            c02011.label = 1;
            document = getDocument(baseUrl2, c02011);
            if (document == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
            filmyOnlineCcProvider2 = filmyOnlineCcProvider;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider2 = (FilmyOnlineCcProvider) c02011.L$1;
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c02011.L$0;
            o56.d(document);
        }
        tw1 bootstrapRoot = filmyOnlineCcProvider2.getBootstrapRoot((bx0) document);
        filmyOnlineCcProvider.cacheBootstrapCsrfToken(bootstrapRoot);
        List<AppAdapter.Item> listBootstrapTitleItems = filmyOnlineCcProvider.bootstrapTitleItems(bootstrapRoot, C02022.INSTANCE);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBootstrapTitleItems) {
            if (obj instanceof TvShow) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getId(), server, qj0Var);
    }

    public final void init(Context context) {
        xv1.f(context, "context");
        webViewResolver = new WebViewResolver(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) throws UnsupportedEncodingException {
        C02051 c02051;
        FilmyOnlineCcProvider filmyOnlineCcProvider;
        if (qj0Var instanceof C02051) {
            c02051 = (C02051) qj0Var;
            int i2 = c02051.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02051.label = i2 - Integer.MIN_VALUE;
            } else {
                c02051 = new C02051(qj0Var);
            }
        } else {
            c02051 = new C02051(qj0Var);
        }
        Object objFetchApiJson = c02051.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02051.label;
        if (i3 == 0) {
            o56.d(objFetchApiJson);
            if (c24.J(str)) {
                return jc0.v(new Genre("/movies", "Filmy", null, 4, null), new Genre("/series", "Seriale", null, 4, null));
            }
            String strEncode = URLEncoder.encode(str, u80.a.name());
            String strQ = cd2.q(getBaseUrl(), "/api/v1/search/", strEncode, "?loader=searchPage");
            String strF = sc0.f(getBaseUrl(), "/search/", strEncode);
            c02051.L$0 = this;
            c02051.label = 1;
            objFetchApiJson = fetchApiJson(strQ, strF, c02051);
            if (objFetchApiJson == tk0Var) {
                return tk0Var;
            }
            filmyOnlineCcProvider = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            filmyOnlineCcProvider = (FilmyOnlineCcProvider) c02051.L$0;
            o56.d(objFetchApiJson);
        }
        return filmyOnlineCcProvider.toTitleItems(filmyOnlineCcProvider.orEmptyJsonArray(((tw1) objFetchApiJson).s("results")));
    }
}
