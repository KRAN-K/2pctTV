package com.streamflixreborn.streamflix.providers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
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
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cc;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.dj1;
import defpackage.dm3;
import defpackage.dz;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.oc0;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tl3;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.zj0;
import java.io.File;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SerienStreamProvider implements Provider {
    private static final String DEFAULT_DOMAIN = "serienstream.to";
    public static final SerienStreamProvider INSTANCE = new SerienStreamProvider();
    private static Context appContext;
    private static final String language;

    @SuppressLint({"StaticFieldLeak"})
    private static final String name;
    private static volatile SerienStreamService service;
    private static volatile String serviceBaseUrl;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface SerienStreamService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            private final tt2 applyBrowserHeaders(tt2 tt2Var) {
                tt2Var.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.SerienStreamProvider$SerienStreamService$Companion$applyBrowserHeaders$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("User-Agent", NetworkClient.USER_AGENT);
                        ck3VarB.d("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8");
                        ck3VarB.d("Accept-Language", "de-DE,de;q=0.9,en-US;q=0.8,en;q=0.7");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                zj0 cookieJar = NetworkClient.INSTANCE.getCookieJar();
                xv1.f(cookieJar, "cookieJar");
                tt2Var.j = cookieJar;
                return tt2Var;
            }

            private final ut2 getOkHttpClient() {
                dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
                tt2 tt2VarA = ae3.a();
                tt2VarA.k = dzVar;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                tt2 tt2VarApplyBrowserHeaders = applyBrowserHeaders(tt2VarA);
                return t00.e(DnsResolver.INSTANCE, tt2VarApplyBrowserHeaders, tt2VarApplyBrowserHeaders);
            }

            private final ut2 getUnsafeOkHttpClient() {
                try {
                    TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.streamflixreborn.streamflix.providers.SerienStreamProvider$SerienStreamService$Companion$getUnsafeOkHttpClient$trustAllCerts$1
                        @Override // javax.net.ssl.X509TrustManager
                        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                            xv1.f(x509CertificateArr, "chain");
                            xv1.f(str, "authType");
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                            xv1.f(x509CertificateArr, "chain");
                            xv1.f(str, "authType");
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public X509Certificate[] getAcceptedIssuers() {
                            return new X509Certificate[0];
                        }
                    }};
                    SSLContext sSLContext = SSLContext.getInstance("SSL");
                    sSLContext.init(null, trustManagerArr, new SecureRandom());
                    SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                    dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
                    tt2 tt2VarA = ae3.a();
                    tt2VarA.k = dzVar;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    tt2VarA.e(30L, timeUnit);
                    tt2VarA.b(30L, timeUnit);
                    xv1.c(socketFactory);
                    TrustManager trustManager = trustManagerArr[0];
                    xv1.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                    tt2VarA.f(socketFactory, (X509TrustManager) trustManager);
                    tt2VarA.d(new cc(2));
                    tt2 tt2VarApplyBrowserHeaders = applyBrowserHeaders(tt2VarA);
                    tt2VarApplyBrowserHeaders.c(DnsResolver.INSTANCE.getDoh());
                    tt2VarApplyBrowserHeaders.h = true;
                    tt2VarApplyBrowserHeaders.i = true;
                    return new ut2(tt2VarApplyBrowserHeaders);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean getUnsafeOkHttpClient$lambda$1(String str, SSLSession sSLSession) {
                return true;
            }

            public final SerienStreamService build(String str) {
                xv1.f(str, "baseUrl");
                ut2 okHttpClient = getOkHttpClient();
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.D(okHttpClient);
                Object objB = r74VarF.z().b(SerienStreamService.class);
                xv1.e(objB, "create(...)");
                return (SerienStreamService) objB;
            }

            public final SerienStreamService buildUnsafe(String str) {
                xv1.f(str, "baseUrl");
                ut2 unsafeOkHttpClient = getUnsafeOkHttpClient();
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.D(unsafeOkHttpClient);
                Object objB = r74VarF.z().b(SerienStreamService.class);
                xv1.e(objB, "create(...)");
                return (SerienStreamService) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getAllTvShows$default(SerienStreamService serienStreamService, int i, String str, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAllTvShows");
                }
                if ((i2 & 2) != 0) {
                    str = "shows";
                }
                return serienStreamService.getAllTvShows(i, str, qj0Var);
            }

            public static /* synthetic */ Object search$default(SerienStreamService serienStreamService, String str, int i, String str2, qj0 qj0Var, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
                }
                if ((i2 & 4) != 0) {
                    str2 = "shows";
                }
                return serienStreamService.search(str, i, str2, qj0Var);
            }
        }

        @mg1("suche")
        Object getAllTvShows(@me3(TMDb3.Params.Key.PAGE) int i, @me3("tab") String str, qj0<? super bx0> qj0Var);

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64)"})
        @mg1
        Object getCustomUrl(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("genre/{genreName}")
        Object getGenre(@tx2("genreName") String str, @me3(TMDb3.Params.Key.PAGE) int i, qj0<? super bx0> qj0Var);

        @mg1(".")
        Object getHome(qj0<? super bx0> qj0Var);

        @mg1("{peopleId}")
        Object getPeople(@tx2(encoded = true, value = "peopleId") String str, qj0<? super bx0> qj0Var);

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/115.0.0.0 Safari/537.36", "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8", "Accept-Language: en-US,en;q=0.5", "Connection: keep-alive"})
        @mg1
        Object getRedirectLink(@qv4 String str, qj0<? super tl3<wl3>> qj0Var);

        @mg1("serien-alphabet")
        Object getSeriesListAlphabet(qj0<? super bx0> qj0Var);

        @mg1("suche?tab=genres")
        Object getSeriesListWithCategories(qj0<? super bx0> qj0Var);

        @mg1("serie/{tvShowName}")
        Object getTvShow(@tx2("tvShowName") String str, qj0<? super bx0> qj0Var);

        @mg1("serie/{tvShowName}/{seasonNumber}/{episodeNumber}")
        Object getTvShowEpisodeServers(@tx2("tvShowName") String str, @tx2("seasonNumber") String str2, @tx2("episodeNumber") String str3, qj0<? super bx0> qj0Var);

        @mg1("serie/{tvShowName}/{seasonNumber}")
        Object getTvShowEpisodes(@tx2("tvShowName") String str, @tx2("seasonNumber") String str2, qj0<? super bx0> qj0Var);

        @mg1("suche")
        Object search(@me3("term") String str, @me3(TMDb3.Params.Key.PAGE) int i, @me3("tab") String str2, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {331, 336, 338}, m = "getEpisodesBySeason")
    public static final class AnonymousClass1 extends sj0 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {365}, m = "getGenre")
    public static final class C03881 extends sj0 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03881(qj0<? super C03881> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {134}, m = "getHome")
    public static final class C03891 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03891(qj0<? super C03891> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$getPeople$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {384}, m = "getPeople")
    public static final class C03901 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03901(qj0<? super C03901> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.getPeople(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {402, 416, 419}, m = "getServers")
    public static final class C03911 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C03911(qj0<? super C03911> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {262, 265, 269}, m = "getTvShow")
    public static final class C03921 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C03921(qj0<? super C03921> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {242}, m = "getTvShows")
    public static final class C03931 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03931(qj0<? super C03931> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.SerienStreamProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.SerienStreamProvider", f = "SerienStreamProvider.kt", l = {211, 221}, m = "search")
    public static final class C03941 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03941(qj0<? super C03941> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SerienStreamProvider.this.search(null, 0, this);
        }
    }

    static {
        byte[] bArrDecode = Base64.decode("U2VyaWVuU3RyZWFt", 2);
        xv1.e(bArrDecode, "decode(...)");
        name = new String(bArrDecode, u80.a);
        language = TranslateLanguage.GERMAN;
    }

    private SerienStreamProvider() {
    }

    private final String bannerCandidate(c11 c11Var, String str, String str2) {
        String strFirstBackdropJpegSrcsetEntry;
        f11 f11VarA0 = c11Var.a0(str);
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        do {
            if (i >= size) {
                strFirstBackdropJpegSrcsetEntry = null;
                break;
            }
            Object obj = f11VarA0.get(i);
            i++;
            SerienStreamProvider serienStreamProvider = INSTANCE;
            String strH = ((c11) obj).h(str2);
            xv1.e(strH, "attr(...)");
            strFirstBackdropJpegSrcsetEntry = serienStreamProvider.firstBackdropJpegSrcsetEntry(strH);
        } while (strFirstBackdropJpegSrcsetEntry == null);
        if (strFirstBackdropJpegSrcsetEntry == null || !isUsableBannerUrl(strFirstBackdropJpegSrcsetEntry)) {
            return null;
        }
        return strFirstBackdropJpegSrcsetEntry;
    }

    private final String currentBaseUrl() {
        return cd2.p("https://", c24.s0(c24.S(c24.S(currentDomain(), "https://"), "http://"), '/'), "/");
    }

    private final String currentDomain() {
        String string = c24.p0(UserPreferences.INSTANCE.getSerienstreamDomain()).toString();
        return c24.J(string) ? DEFAULT_DOMAIN : string;
    }

    private final String firstBackdropJpegSrcsetEntry(String str) {
        Object obj;
        List<String> listSrcsetEntries = srcsetEntries(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listSrcsetEntries) {
            if (isUsableBannerUrl((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!looksLikeJpegUrl((String) obj));
        String str2 = (String) obj;
        return str2 == null ? (String) ic0.V(arrayList) : str2;
    }

    private final String firstJpegSrcsetEntry(String str) {
        Object next;
        List<String> listSrcsetEntries = srcsetEntries(str);
        Iterator<T> it = listSrcsetEntries.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!looksLikeJpegUrl((String) next));
        String str2 = (String) next;
        return str2 == null ? (String) ic0.V(listSrcsetEntries) : str2;
    }

    private final String firstSrcsetEntry(String str) {
        Object next;
        List<String> listSrcsetEntries = srcsetEntries(str);
        Iterator<T> it = listSrcsetEntries.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!looksLikeJpegUrl((String) next));
        String str2 = (String) next;
        return str2 == null ? (String) ic0.V(listSrcsetEntries) : str2;
    }

    private final String getEpisodeIdFromLink(String str) {
        return ic0.a0(ic0.p0(pathSegments(str), 3), "/", null, null, null, 62);
    }

    private final String getSeasonIdFromLink(String str) {
        List<String> listPathSegments = pathSegments(str);
        String str2 = (String) ic0.W(0, listPathSegments);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) ic0.W(1, listPathSegments);
        List listV = jc0.v(str2, str3 != null ? str3 : "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        return ic0.a0(arrayList, "/", null, null, null, 62);
    }

    private final SerienStreamService getService() {
        String strCurrentBaseUrl = currentBaseUrl();
        SerienStreamService serienStreamService = service;
        if (serienStreamService != null && xv1.a(serviceBaseUrl, strCurrentBaseUrl)) {
            return serienStreamService;
        }
        synchronized (this) {
            SerienStreamService serienStreamService2 = service;
            if (serienStreamService2 != null && xv1.a(serviceBaseUrl, strCurrentBaseUrl)) {
                return serienStreamService2;
            }
            SerienStreamService serienStreamServiceBuild = SerienStreamService.Companion.build(strCurrentBaseUrl);
            service = serienStreamServiceBuild;
            serviceBaseUrl = strCurrentBaseUrl;
            return serienStreamServiceBuild;
        }
    }

    private final String getTvShowIdFromLink(String str) {
        String str2 = (String) ic0.V(pathSegments(str));
        return str2 == null ? "" : str2;
    }

    private final boolean isUsableBannerUrl(String str) {
        return (c24.J(str) || k24.u(str, "data:", true) || k24.u(str, "javascript:", true) || str.equals("#") || !c24.w(str, "/backdrop/", true) || c24.w(str, "/assets/", true) || c24.w(str, "/logos/", true) || k24.m(c24.i0(str, "?", str), ".svg", true)) ? false : true;
    }

    private final boolean isUsablePosterUrl(String str) {
        return (c24.J(str) || k24.u(str, "data:", true) || k24.u(str, "javascript:", true) || str.equals("#") || c24.w(str, "/backdrop/", true) || c24.w(str, "/assets/", true) || c24.w(str, "/logos/", true) || c24.w(str, "placeholder", true) || c24.w(str, "default", true) || k24.m(c24.i0(str, "?", str), ".svg", true)) ? false : true;
    }

    private final boolean looksLikeJpegUrl(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        return k24.m(lowerCase, ".jpg", false) || k24.m(lowerCase, ".jpeg", false) || c24.w(lowerCase, "format=jpg", false) || c24.w(lowerCase, "format=jpeg", false);
    }

    private final List<String> pathSegments(String str) {
        Object objA;
        try {
            objA = (k24.u(str, "http://", true) || k24.u(str, "https://", true)) ? Uri.parse(str) : Uri.parse("https://".concat(str));
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        Uri uri = (Uri) objA;
        if (uri == null) {
            return j21.R;
        }
        List<String> pathSegments = uri.getPathSegments();
        xv1.e(pathSegments, "getPathSegments(...)");
        ArrayList arrayList = new ArrayList(kc0.B(pathSegments, 10));
        for (String str2 : pathSegments) {
            xv1.c(str2);
            arrayList.add(c24.p0(str2).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str3 = (String) obj;
            if (!c24.J(str3) && !str3.equals("serie")) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final String posterCandidate(c11 c11Var, String str, String str2) {
        String strH;
        String strFirstSrcsetEntry;
        c11 c11VarB0 = c11Var.b0(str);
        if (c11VarB0 == null || (strH = c11VarB0.h(str2)) == null || (strFirstSrcsetEntry = firstSrcsetEntry(strH)) == null || !isUsablePosterUrl(strFirstSrcsetEntry)) {
            return null;
        }
        return strFirstSrcsetEntry;
    }

    private final List<String> srcsetEntries(String str) {
        List listA0 = c24.a0(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listA0.iterator();
        while (it.hasNext()) {
            String string = c24.p0((String) it.next()).toString();
            String strI0 = c24.i0(string, " ", string);
            if (c24.J(strI0)) {
                strI0 = null;
            }
            if (strI0 != null) {
                arrayList.add(strI0);
            }
        }
        return arrayList;
    }

    public final String extractBanner(c11 c11Var) {
        String strFirstBackdropJpegSrcsetEntry;
        xv1.f(c11Var, "<this>");
        String strBannerCandidate = bannerCandidate(c11Var, "img[data-src]", "data-src");
        if (strBannerCandidate != null) {
            return strBannerCandidate;
        }
        String strBannerCandidate2 = bannerCandidate(c11Var, "img[data-srcset]", "data-srcset");
        if (strBannerCandidate2 != null) {
            return strBannerCandidate2;
        }
        f11 f11VarA0 = c11Var.a0("source[data-srcset]");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        do {
            if (i >= size) {
                strFirstBackdropJpegSrcsetEntry = null;
                break;
            }
            Object obj = f11VarA0.get(i);
            i++;
            SerienStreamProvider serienStreamProvider = INSTANCE;
            String strH = ((c11) obj).h("data-srcset");
            xv1.e(strH, "attr(...)");
            strFirstBackdropJpegSrcsetEntry = serienStreamProvider.firstBackdropJpegSrcsetEntry(strH);
        } while (strFirstBackdropJpegSrcsetEntry == null);
        if (strFirstBackdropJpegSrcsetEntry != null) {
            String str = isUsableBannerUrl(strFirstBackdropJpegSrcsetEntry) ? strFirstBackdropJpegSrcsetEntry : null;
            if (str != null) {
                return str;
            }
        }
        String strBannerCandidate3 = bannerCandidate(c11Var, "img[srcset]", "srcset");
        if (strBannerCandidate3 != null) {
            return strBannerCandidate3;
        }
        String strBannerCandidate4 = bannerCandidate(c11Var, "img[src]", "src");
        return strBannerCandidate4 != null ? strBannerCandidate4 : "";
    }

    public final String extractPoster(c11 c11Var) {
        String strFirstJpegSrcsetEntry;
        xv1.f(c11Var, "<this>");
        String strPosterCandidate = posterCandidate(c11Var, "img[data-src]", "data-src");
        if (strPosterCandidate != null) {
            return strPosterCandidate;
        }
        String strPosterCandidate2 = posterCandidate(c11Var, "img[data-srcset]", "data-srcset");
        if (strPosterCandidate2 != null) {
            return strPosterCandidate2;
        }
        f11 f11VarA0 = c11Var.a0("source[data-srcset]");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        do {
            if (i >= size) {
                strFirstJpegSrcsetEntry = null;
                break;
            }
            Object obj = f11VarA0.get(i);
            i++;
            SerienStreamProvider serienStreamProvider = INSTANCE;
            String strH = ((c11) obj).h("data-srcset");
            xv1.e(strH, "attr(...)");
            strFirstJpegSrcsetEntry = serienStreamProvider.firstJpegSrcsetEntry(strH);
        } while (strFirstJpegSrcsetEntry == null);
        if (strFirstJpegSrcsetEntry != null) {
            String str = isUsablePosterUrl(strFirstJpegSrcsetEntry) ? strFirstJpegSrcsetEntry : null;
            if (str != null) {
                return str;
            }
        }
        String strPosterCandidate3 = posterCandidate(c11Var, "img[srcset]", "srcset");
        if (strPosterCandidate3 != null) {
            return strPosterCandidate3;
        }
        String strPosterCandidate4 = posterCandidate(c11Var, "img[src]", "src");
        return strPosterCandidate4 != null ? strPosterCandidate4 : "";
    }

    public final String extractShowBanner(bx0 bx0Var) {
        String strExtractBanner;
        xv1.f(bx0Var, "<this>");
        c11 c11VarB0 = bx0Var.b0(".backdrop-picture picture");
        if (c11VarB0 != null && (strExtractBanner = extractBanner(c11VarB0)) != null) {
            if (c24.J(strExtractBanner)) {
                strExtractBanner = null;
            }
            if (strExtractBanner != null) {
                return strExtractBanner;
            }
        }
        return extractBanner(bx0Var);
    }

    public final String extractShowPoster(bx0 bx0Var) {
        String strExtractPoster;
        xv1.f(bx0Var, "<this>");
        c11 c11VarB0 = bx0Var.b0(".show-cover-mobile picture");
        String str = null;
        if (c11VarB0 != null && (strExtractPoster = extractPoster(c11VarB0)) != null) {
            if (c24.J(strExtractPoster)) {
                strExtractPoster = null;
            }
            if (strExtractPoster != null) {
                return strExtractPoster;
            }
        }
        f11 f11VarA0 = bx0Var.a0("div.col-3.col-md-3.col-lg-2 picture");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        while (i < size) {
            Object obj = f11VarA0.get(i);
            i++;
            c11 c11Var = (c11) obj;
            SerienStreamProvider serienStreamProvider = INSTANCE;
            xv1.c(c11Var);
            String strExtractPoster2 = serienStreamProvider.extractPoster(c11Var);
            if (c24.J(strExtractPoster2)) {
                strExtractPoster2 = null;
            }
            if (strExtractPoster2 != null) {
                str = strExtractPoster2;
                break;
            }
        }
        return str != null ? str : extractPoster(bx0Var);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return currentBaseUrl();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x0117  */
    /* JADX WARN: Code duplicated, block: B:49:0x011c  */
    /* JADX WARN: Code duplicated, block: B:50:0x011d A[PHI: r4
  0x011d: PHI (r4v9 bx0) = (r4v5 bx0), (r4v10 bx0) binds: [B:42:0x00fe, B:49:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX WARN: Code duplicated, block: B:55:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:66:0x0175  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01da  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0183 A[SYNTHETIC] */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        SerienStreamProvider serienStreamProvider;
        int i;
        String string;
        bx0 bx0Var;
        int i2;
        String string2;
        String strD0;
        TvShow tvShow;
        bx0 bx0Var2;
        Iterable iterable;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i3;
        c11 c11Var;
        c11 c11VarB0;
        int iIntValue;
        Iterator it;
        String overview;
        Object next;
        Episode episode;
        c11 c11VarB1;
        String strL;
        c11 c11VarB2;
        String poster;
        String strD1;
        String string3;
        Integer numK;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object tvShowEpisodes = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i5 = anonymousClass2.label;
        if (i5 == 0) {
            o56.d(tvShowEpisodes);
            List listA0 = c24.a0(str, new String[]{"/"}, 0, 6);
            String str2 = (String) listA0.get(0);
            String str3 = (String) listA0.get(1);
            Matcher matcherY = t00.y("\\d+", "compile(...)", str3, "input", str3);
            xv1.e(matcherY, "matcher(...)");
            b92 b92VarA = b56.a(matcherY, 0, str3);
            xv1.c(b92VarA);
            int i6 = Integer.parseInt(b92VarA.c());
            SerienStreamService service2 = getService();
            anonymousClass2.L$0 = this;
            anonymousClass2.I$0 = i6;
            anonymousClass2.label = 1;
            tvShowEpisodes = service2.getTvShowEpisodes(str2, str3, anonymousClass2);
            if (tvShowEpisodes != tk0Var) {
                serienStreamProvider = this;
                i = i6;
            }
            return tk0Var;
        }
        if (i5 == 1) {
            int i7 = anonymousClass2.I$0;
            serienStreamProvider = (SerienStreamProvider) anonymousClass2.L$0;
            o56.d(tvShowEpisodes);
            i = i7;
        } else {
            if (i5 == 2) {
                i2 = anonymousClass2.I$0;
                bx0Var = (bx0) anonymousClass2.L$0;
                o56.d(tvShowEpisodes);
                tvShow = (TvShow) tvShowEpisodes;
                if (tvShow != null) {
                    TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
                    String id = tvShow.getId();
                    String language2 = INSTANCE.getLanguage();
                    anonymousClass2.L$0 = bx0Var;
                    anonymousClass2.label = 3;
                    tvShowEpisodes = tmdbUtils.getEpisodesBySeason(id, i2, language2, anonymousClass2);
                    if (tvShowEpisodes != tk0Var) {
                        bx0Var2 = bx0Var;
                    }
                    return tk0Var;
                }
                iterable = j21.R;
                bx0Var2 = bx0Var;
                f11VarA0 = bx0Var2.a0("tr.episode-row");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj = f11VarA0.get(i3);
                    i3++;
                    c11Var = (c11) obj;
                    c11VarB0 = c11Var.b0(".episode-number-cell");
                    if (c11VarB0 != null || (strD1 = c11VarB0.d0()) == null || (string3 = c24.p0(strD1).toString()) == null || (numK = j24.k(string3)) == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = numK.intValue();
                    }
                    it = iterable.iterator();
                    do {
                        overview = null;
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((Episode) next).getNumber() != iIntValue);
                    episode = (Episode) next;
                    String strH = c11Var.h("onclick");
                    xv1.e(strH, "attr(...)");
                    String strF0 = c24.f0(strH, "window.location='", strH);
                    String episodeIdFromLink = INSTANCE.getEpisodeIdFromLink(c24.i0(strF0, "'", strF0));
                    if (episode != null || (strL = episode.getTitle()) == null) {
                        c11VarB1 = c11Var.b0(".episode-title-ger");
                        if (c11VarB1 != null) {
                            strL = c11VarB1.d0();
                        } else {
                            strL = null;
                        }
                        if (strL == null) {
                            c11VarB2 = c11Var.b0(".episode-title-eng");
                            if (c11VarB2 != null) {
                                strL = c11VarB2.d0();
                            } else {
                                strL = null;
                            }
                            if (strL == null) {
                                strL = cd2.l(iIntValue, "Episode ");
                            }
                        }
                    }
                    String str4 = strL;
                    if (episode != null) {
                        poster = episode.getPoster();
                    } else {
                        poster = null;
                    }
                    if (episode != null) {
                        overview = episode.getOverview();
                    }
                    arrayList.add(new Episode(episodeIdFromLink, iIntValue, str4, null, poster, overview, null, null, 200, null));
                }
                return arrayList;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bx0Var2 = (bx0) anonymousClass2.L$0;
            o56.d(tvShowEpisodes);
        }
        iterable = (List) tvShowEpisodes;
        if (iterable == null) {
            bx0Var = bx0Var2;
            iterable = j21.R;
            bx0Var2 = bx0Var;
        }
        f11VarA0 = bx0Var2.a0("tr.episode-row");
        xv1.e(f11VarA0, "select(...)");
        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        size = f11VarA0.size();
        i3 = 0;
        while (i3 < size) {
            Object obj2 = f11VarA0.get(i3);
            i3++;
            c11Var = (c11) obj2;
            c11VarB0 = c11Var.b0(".episode-number-cell");
            if (c11VarB0 != null) {
                iIntValue = 0;
            } else {
                iIntValue = 0;
            }
            it = iterable.iterator();
            do {
                overview = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Episode) next).getNumber() != iIntValue);
            episode = (Episode) next;
            String strH2 = c11Var.h("onclick");
            xv1.e(strH2, "attr(...)");
            String strF1 = c24.f0(strH2, "window.location='", strH2);
            String episodeIdFromLink2 = INSTANCE.getEpisodeIdFromLink(c24.i0(strF1, "'", strF1));
            if (episode != null) {
                c11VarB1 = c11Var.b0(".episode-title-ger");
                if (c11VarB1 != null) {
                    strL = c11VarB1.d0();
                } else {
                    strL = null;
                }
                if (strL == null) {
                    c11VarB2 = c11Var.b0(".episode-title-eng");
                    if (c11VarB2 != null) {
                        strL = c11VarB2.d0();
                    } else {
                        strL = null;
                    }
                    if (strL == null) {
                        strL = cd2.l(iIntValue, "Episode ");
                    }
                }
            } else {
                c11VarB1 = c11Var.b0(".episode-title-ger");
                if (c11VarB1 != null) {
                    strL = c11VarB1.d0();
                } else {
                    strL = null;
                }
                if (strL == null) {
                    c11VarB2 = c11Var.b0(".episode-title-eng");
                    if (c11VarB2 != null) {
                        strL = c11VarB2.d0();
                    } else {
                        strL = null;
                    }
                    if (strL == null) {
                        strL = cd2.l(iIntValue, "Episode ");
                    }
                }
            }
            String str5 = strL;
            if (episode != null) {
                poster = episode.getPoster();
            } else {
                poster = null;
            }
            if (episode != null) {
                overview = episode.getOverview();
            }
            arrayList.add(new Episode(episodeIdFromLink2, iIntValue, str5, null, poster, overview, null, null, 200, null));
        }
        return arrayList;
        bx0 bx0Var3 = (bx0) tvShowEpisodes;
        c11 c11VarB3 = bx0Var3.b0("h1");
        if (c11VarB3 == null || (strD0 = c11VarB3.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
            string = "";
        }
        String str6 = (String) ic0.V(c24.a0(string, new String[]{" Staffel"}, 0, 6));
        String str7 = (str6 == null || (string2 = c24.p0(str6).toString()) == null) ? "" : string2;
        TmdbUtils tmdbUtils2 = TmdbUtils.INSTANCE;
        String language3 = serienStreamProvider.getLanguage();
        anonymousClass2.L$0 = bx0Var3;
        anonymousClass2.I$0 = i;
        anonymousClass2.label = 2;
        Object tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils2, str7, null, language3, anonymousClass2, 2, null);
        if (tvShow$default != tk0Var) {
            bx0Var = bx0Var3;
            tvShowEpisodes = tvShow$default;
            i2 = i;
            tvShow = (TvShow) tvShowEpisodes;
            if (tvShow != null) {
                TmdbUtils tmdbUtils3 = TmdbUtils.INSTANCE;
                String id2 = tvShow.getId();
                String language4 = INSTANCE.getLanguage();
                anonymousClass2.L$0 = bx0Var;
                anonymousClass2.label = 3;
                tvShowEpisodes = tmdbUtils3.getEpisodesBySeason(id2, i2, language4, anonymousClass2);
                if (tvShowEpisodes != tk0Var) {
                    bx0Var2 = bx0Var;
                    iterable = (List) tvShowEpisodes;
                    if (iterable == null) {
                        bx0Var = bx0Var2;
                        iterable = j21.R;
                        bx0Var2 = bx0Var;
                    }
                }
            } else {
                iterable = j21.R;
                bx0Var2 = bx0Var;
            }
            f11VarA0 = bx0Var2.a0("tr.episode-row");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i3 = 0;
            while (i3 < size) {
                Object obj3 = f11VarA0.get(i3);
                i3++;
                c11Var = (c11) obj3;
                c11VarB0 = c11Var.b0(".episode-number-cell");
                if (c11VarB0 != null) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                it = iterable.iterator();
                do {
                    overview = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Episode) next).getNumber() != iIntValue);
                episode = (Episode) next;
                String strH3 = c11Var.h("onclick");
                xv1.e(strH3, "attr(...)");
                String strF2 = c24.f0(strH3, "window.location='", strH3);
                String episodeIdFromLink3 = INSTANCE.getEpisodeIdFromLink(c24.i0(strF2, "'", strF2));
                if (episode != null) {
                    c11VarB1 = c11Var.b0(".episode-title-ger");
                    if (c11VarB1 != null) {
                        strL = c11VarB1.d0();
                    } else {
                        strL = null;
                    }
                    if (strL == null) {
                        c11VarB2 = c11Var.b0(".episode-title-eng");
                        if (c11VarB2 != null) {
                            strL = c11VarB2.d0();
                        } else {
                            strL = null;
                        }
                        if (strL == null) {
                            strL = cd2.l(iIntValue, "Episode ");
                        }
                    }
                } else {
                    c11VarB1 = c11Var.b0(".episode-title-ger");
                    if (c11VarB1 != null) {
                        strL = c11VarB1.d0();
                    } else {
                        strL = null;
                    }
                    if (strL == null) {
                        c11VarB2 = c11Var.b0(".episode-title-eng");
                        if (c11VarB2 != null) {
                            strL = c11VarB2.d0();
                        } else {
                            strL = null;
                        }
                        if (strL == null) {
                            strL = cd2.l(iIntValue, "Episode ");
                        }
                    }
                }
                String str8 = strL;
                if (episode != null) {
                    poster = episode.getPoster();
                } else {
                    poster = null;
                }
                if (episode != null) {
                    overview = episode.getOverview();
                }
                arrayList.add(new Episode(episodeIdFromLink3, iIntValue, str8, null, poster, overview, null, null, 200, null));
            }
            return arrayList;
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C03881 c03881;
        SerienStreamProvider serienStreamProvider;
        List list;
        Exception e;
        String string;
        String tvShowIdFromLink;
        String strD0;
        String string2;
        String strH;
        String str2 = str;
        int i2 = i;
        if (qj0Var instanceof C03881) {
            c03881 = (C03881) qj0Var;
            int i3 = c03881.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03881.label = i3 - Integer.MIN_VALUE;
                serienStreamProvider = this;
            } else {
                serienStreamProvider = this;
                c03881 = serienStreamProvider.new C03881(qj0Var);
            }
        } else {
            serienStreamProvider = this;
            c03881 = serienStreamProvider.new C03881(qj0Var);
        }
        Object obj = c03881.result;
        tk0 tk0Var = tk0.R;
        int i4 = c03881.label;
        if (i4 == 0) {
            o56.d(obj);
            try {
                ArrayList arrayList = new ArrayList();
                SerienStreamService service2 = serienStreamProvider.getService();
                c03881.L$0 = str2;
                c03881.L$1 = arrayList;
                c03881.I$0 = i2;
                c03881.label = 1;
                Object genre = service2.getGenre(str2, i2, c03881);
                if (genre == tk0Var) {
                    return tk0Var;
                }
                list = arrayList;
                obj = genre;
            } catch (Exception e2) {
                e = e2;
                Log.e("SerienStreamProvider", "Error fetching genre " + str2 + " page " + i2, e);
                return new Genre(str2, str2, j21.R);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = c03881.I$0;
            List list2 = (List) c03881.L$1;
            String str3 = (String) c03881.L$0;
            try {
                o56.d(obj);
                i2 = i5;
                str2 = str3;
                list = list2;
            } catch (Exception e3) {
                e = e3;
                i2 = i5;
                str2 = str3;
                Log.e("SerienStreamProvider", "Error fetching genre " + str2 + " page " + i2, e);
                return new Genre(str2, str2, j21.R);
            }
        }
        f11 f11VarA0 = ((bx0) obj).a0("div.row.g-3 > div");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = f11VarA0.get(i6);
            i6++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB0 = c11Var.b0("a");
            String str4 = "";
            if (c11VarB0 == null || (strH = c11VarB0.h("href")) == null || (tvShowIdFromLink = INSTANCE.getTvShowIdFromLink(strH)) == null) {
                tvShowIdFromLink = "";
            }
            c11 c11VarB1 = c11Var.b0("h6");
            if (c11VarB1 != null && (strD0 = c11VarB1.d0()) != null && (string2 = c24.p0(strD0).toString()) != null) {
                str4 = string2;
            }
            SerienStreamProvider serienStreamProvider2 = INSTANCE;
            arrayList2.add(Boolean.valueOf(list.add(new TvShow(tvShowIdFromLink, str4, null, null, null, null, null, null, serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractPoster(c11Var)), null, null, null, null, null, null, null, null, false, 261884, null))));
        }
        if (str2.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(str2.charAt(0));
            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            sb.append((Object) upperCase);
            String strSubstring = str2.substring(1);
            xv1.e(strSubstring, "substring(...)");
            sb.append(strSubstring);
            string = sb.toString();
        } else {
            string = str2;
        }
        return new Genre(str2, string, list);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C03891 c03891;
        SerienStreamProvider serienStreamProvider;
        String string;
        f11 f11Var;
        String strD0;
        String string2;
        String strD1;
        String strD2;
        String string3;
        String strD3;
        String string4;
        Object obj;
        int i;
        int i2;
        Object obj2;
        String str;
        Object obj3;
        String string5;
        String string6;
        String string7;
        String str2;
        if (qj0Var instanceof C03891) {
            c03891 = (C03891) qj0Var;
            int i3 = c03891.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c03891.label = i3 - Integer.MIN_VALUE;
                serienStreamProvider = this;
            } else {
                serienStreamProvider = this;
                c03891 = serienStreamProvider.new C03891(qj0Var);
            }
        } else {
            serienStreamProvider = this;
            c03891 = serienStreamProvider.new C03891(qj0Var);
        }
        Object home = c03891.result;
        tk0 tk0Var = tk0.R;
        int i4 = c03891.label;
        if (i4 == 0) {
            o56.d(home);
            SerienStreamService service2 = serienStreamProvider.getService();
            c03891.label = 1;
            home = service2.getHome(c03891);
            if (home == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(home);
        }
        bx0 bx0Var = (bx0) home;
        ArrayList arrayList = new ArrayList();
        f11 f11VarA0 = bx0Var.a0(".home-hero-slide");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj4 = f11VarA0.get(i5);
            int i6 = i5 + 1;
            c11 c11Var = (c11) obj4;
            SerienStreamProvider serienStreamProvider2 = INSTANCE;
            c11 c11VarB0 = c11Var.b0("a.home-hero-cta");
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH == null) {
                strH = "";
            }
            String tvShowIdFromLink = serienStreamProvider2.getTvShowIdFromLink(strH);
            c11 c11VarB1 = c11Var.b0("h2.home-hero-title");
            String strD4 = c11VarB1 != null ? c11VarB1.d0() : null;
            String str3 = strD4 == null ? "" : strD4;
            f11 f11VarA1 = c11Var.a0("picture.home-hero-bg img");
            ArrayList arrayListU = t00.u(f11VarA1, "select(...)");
            int size2 = f11VarA1.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj5 = f11VarA1.get(i7);
                i7++;
                String strH2 = ((c11) obj5).h("srcset");
                xv1.e(strH2, "attr(...)");
                oc0.F(c24.a0(strH2, new String[]{","}, 0, 6), arrayListU);
                f11VarA0 = f11VarA0;
            }
            f11 f11Var2 = f11VarA0;
            boolean z = false;
            int size3 = arrayListU.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size3) {
                    obj = null;
                    break;
                }
                obj = arrayListU.get(i8);
                i8++;
                int i9 = size3;
                if (c24.w((String) obj, "hero-2x-desktop", z)) {
                    break;
                }
                size3 = i9;
                z = false;
            }
            String str4 = (String) obj;
            String str5 = " ";
            if (str4 == null || (string7 = c24.p0(str4).toString()) == null || (str2 = (String) ic0.V(c24.a0(string7, new String[]{" "}, 0, 6))) == null) {
                f11 f11VarA2 = c11Var.a0("picture.home-hero-bg source[type='image/webp']");
                ArrayList arrayListU2 = t00.u(f11VarA2, "select(...)");
                int size4 = f11VarA2.size();
                int i10 = 0;
                while (i10 < size4) {
                    Object obj6 = f11VarA2.get(i10);
                    i10++;
                    String str6 = str5;
                    String strH3 = ((c11) obj6).h("srcset");
                    xv1.e(strH3, "attr(...)");
                    oc0.F(c24.a0(strH3, new String[]{","}, 0, 6), arrayListU2);
                    f11VarA2 = f11VarA2;
                    str5 = str6;
                    size = size;
                    i6 = i6;
                }
                String str7 = str5;
                i = size;
                i2 = i6;
                int size5 = arrayListU2.size();
                int i11 = 0;
                do {
                    if (i11 >= size5) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayListU2.get(i11);
                    i11++;
                } while (!c24.w((String) obj2, "hero-2x-desktop", false));
                String str8 = (String) obj2;
                String str9 = (str8 == null || (string6 = c24.p0(str8).toString()) == null) ? null : (String) ic0.V(c24.a0(string6, new String[]{str7}, 0, 6));
                if (str9 == null) {
                    f11 f11VarA3 = c11Var.a0("picture.home-hero-bg source[type='image/avif']");
                    ArrayList arrayListU3 = t00.u(f11VarA3, "select(...)");
                    int size6 = f11VarA3.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        Object obj7 = f11VarA3.get(i12);
                        i12++;
                        String strH4 = ((c11) obj7).h("srcset");
                        xv1.e(strH4, "attr(...)");
                        oc0.F(c24.a0(strH4, new String[]{","}, 0, 6), arrayListU3);
                    }
                    int size7 = arrayListU3.size();
                    int i13 = 0;
                    do {
                        if (i13 >= size7) {
                            obj3 = null;
                            break;
                        }
                        obj3 = arrayListU3.get(i13);
                        i13++;
                    } while (!c24.w((String) obj3, "hero-2x-desktop", false));
                    String str10 = (String) obj3;
                    str = (str10 == null || (string5 = c24.p0(str10).toString()) == null) ? null : (String) ic0.V(c24.a0(string5, new String[]{str7}, 0, 6));
                } else {
                    str = str9;
                }
            } else {
                str = str2;
                i = size;
                i2 = i6;
            }
            arrayList2.add(new TvShow(tvShowIdFromLink, str3, null, null, null, null, null, null, null, serienStreamProvider2.normalizeImageUrl(str), null, null, null, null, null, null, null, false, 261628, null));
            f11VarA0 = f11Var2;
            size = i;
            i5 = i2;
        }
        int i14 = 0;
        arrayList.add(new Category("", arrayList2));
        f11 f11VarA4 = bx0Var.a0(".trending-widget .swiper-slide");
        xv1.e(f11VarA4, "select(...)");
        ArrayList arrayList3 = new ArrayList(kc0.B(f11VarA4, 10));
        int size8 = f11VarA4.size();
        int i15 = 0;
        while (i15 < size8) {
            Object obj8 = f11VarA4.get(i15);
            i15++;
            c11 c11Var2 = (c11) obj8;
            SerienStreamProvider serienStreamProvider3 = INSTANCE;
            c11 c11VarB2 = c11Var2.b0("h3.trend-title a");
            String strH5 = c11VarB2 != null ? c11VarB2.h("href") : null;
            if (strH5 == null) {
                strH5 = "";
            }
            String tvShowIdFromLink2 = serienStreamProvider3.getTvShowIdFromLink(strH5);
            c11 c11VarB3 = c11Var2.b0("h3.trend-title a");
            arrayList3.add(new TvShow(tvShowIdFromLink2, (c11VarB3 == null || (strD3 = c11VarB3.d0()) == null || (string4 = c24.p0(strD3).toString()) == null) ? "" : string4, null, null, null, null, null, null, serienStreamProvider3.normalizeImageUrl(serienStreamProvider3.extractPoster(c11Var2)), null, null, null, null, null, null, null, null, false, 261884, null));
        }
        arrayList.add(new Category("Angesagt", arrayList3));
        f11 f11VarA5 = bx0Var.a0("section.continue-widget.new-shows-slider .swiper-slide");
        xv1.e(f11VarA5, "select(...)");
        ArrayList arrayList4 = new ArrayList(kc0.B(f11VarA5, 10));
        int size9 = f11VarA5.size();
        int i16 = 0;
        while (i16 < size9) {
            Object obj9 = f11VarA5.get(i16);
            i16++;
            c11 c11Var3 = (c11) obj9;
            SerienStreamProvider serienStreamProvider4 = INSTANCE;
            c11 c11VarB4 = c11Var3.b0("a.continue-cover, h3.continue-title a");
            String strH6 = c11VarB4 != null ? c11VarB4.h("href") : null;
            if (strH6 == null) {
                strH6 = "";
            }
            String tvShowIdFromLink3 = serienStreamProvider4.getTvShowIdFromLink(strH6);
            c11 c11VarB5 = c11Var3.b0("h3.continue-title a");
            arrayList4.add(new TvShow(tvShowIdFromLink3, (c11VarB5 == null || (strD2 = c11VarB5.d0()) == null || (string3 = c24.p0(strD2).toString()) == null) ? "" : string3, null, null, null, null, null, null, serienStreamProvider4.normalizeImageUrl(serienStreamProvider4.extractPoster(c11Var3)), null, null, null, null, null, null, null, null, false, 261884, null));
        }
        arrayList.add(new Category("Neu auf S.to", arrayList4));
        f11 f11VarA6 = bx0Var.a0("#discover-blocks .col");
        xv1.e(f11VarA6, "select(...)");
        int size10 = f11VarA6.size();
        int i17 = 0;
        while (i17 < size10) {
            Object obj10 = f11VarA6.get(i17);
            i17++;
            c11 c11Var4 = (c11) obj10;
            c11 c11VarB6 = c11Var4.b0("h4");
            if (c11VarB6 == null || (strD1 = c11VarB6.d0()) == null || (string = c24.p0(strD1).toString()) == null) {
                string = "";
            }
            if (string.length() > 0) {
                f11 f11VarA7 = c11Var4.a0("li");
                xv1.e(f11VarA7, "select(...)");
                ArrayList arrayList5 = new ArrayList(kc0.B(f11VarA7, 10));
                int size11 = f11VarA7.size();
                int i18 = i14;
                while (i18 < size11) {
                    Object obj11 = f11VarA7.get(i18);
                    i18++;
                    c11 c11Var5 = (c11) obj11;
                    SerienStreamProvider serienStreamProvider5 = INSTANCE;
                    f11 f11Var3 = f11VarA6;
                    c11 c11VarB7 = c11Var5.b0("a");
                    String strH7 = c11VarB7 != null ? c11VarB7.h("href") : null;
                    if (strH7 == null) {
                        strH7 = "";
                    }
                    String tvShowIdFromLink4 = serienStreamProvider5.getTvShowIdFromLink(strH7);
                    c11 c11VarB8 = c11Var5.b0("span.h6");
                    arrayList5.add(new TvShow(tvShowIdFromLink4, (c11VarB8 == null || (strD0 = c11VarB8.d0()) == null || (string2 = c24.p0(strD0).toString()) == null) ? "" : string2, null, null, null, null, null, null, serienStreamProvider5.normalizeImageUrl(serienStreamProvider5.extractPoster(c11Var5)), null, null, null, null, null, null, null, null, false, 261884, null));
                    f11VarA6 = f11Var3;
                }
                f11Var = f11VarA6;
                arrayList.add(new Category(string, arrayList5));
            } else {
                f11Var = f11VarA6;
            }
            f11VarA6 = f11Var;
            i14 = 0;
        }
        f11 f11VarA8 = bx0Var.a0("div.carousel:contains(Derzeit beliebt) div.coverListItem");
        xv1.e(f11VarA8, "select(...)");
        ArrayList arrayList6 = new ArrayList(kc0.B(f11VarA8, 10));
        int size12 = f11VarA8.size();
        int i19 = 0;
        while (i19 < size12) {
            Object obj12 = f11VarA8.get(i19);
            i19++;
            c11 c11Var6 = (c11) obj12;
            SerienStreamProvider serienStreamProvider6 = INSTANCE;
            c11 c11VarB9 = c11Var6.b0("a");
            String strH8 = c11VarB9 != null ? c11VarB9.h("href") : null;
            if (strH8 == null) {
                strH8 = "";
            }
            String tvShowIdFromLink5 = serienStreamProvider6.getTvShowIdFromLink(strH8);
            c11 c11VarB10 = c11Var6.b0("a h3");
            String strD5 = c11VarB10 != null ? c11VarB10.d0() : null;
            arrayList6.add(new TvShow(tvShowIdFromLink5, strD5 == null ? "" : strD5, null, null, null, null, null, null, serienStreamProvider6.normalizeImageUrl(serienStreamProvider6.extractPoster(c11Var6)), null, null, null, null, null, null, null, null, false, 261884, null));
        }
        arrayList.add(new Category("Derzeit beliebte Serien", arrayList6));
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return t00.p(currentBaseUrl(), "assets/logos/logo.svg");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) throws Exception {
        throw new Exception("Keine Filme verfügbar");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) throws Exception {
        throw new Exception("Keine Filme verfügbar");
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) {
        C03901 c03901;
        SerienStreamProvider serienStreamProvider;
        String str2;
        String str3;
        String strH;
        String tvShowIdFromLink;
        if (qj0Var instanceof C03901) {
            c03901 = (C03901) qj0Var;
            int i2 = c03901.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03901.label = i2 - Integer.MIN_VALUE;
                serienStreamProvider = this;
            } else {
                serienStreamProvider = this;
                c03901 = serienStreamProvider.new C03901(qj0Var);
            }
        } else {
            serienStreamProvider = this;
            c03901 = serienStreamProvider.new C03901(qj0Var);
        }
        Object obj = c03901.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03901.label;
        if (i3 == 0) {
            o56.d(obj);
            if (i > 1) {
                return new People(str, "", null, null, null, null, null, null, 252, null);
            }
            SerienStreamService service2 = serienStreamProvider.getService();
            c03901.L$0 = str;
            c03901.label = 1;
            Object people = service2.getPeople(str, c03901);
            if (people == tk0Var) {
                return tk0Var;
            }
            str2 = str;
            obj = people;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) c03901.L$0;
            o56.d(obj);
            str2 = str4;
        }
        bx0 bx0Var = (bx0) obj;
        c11 c11VarB0 = bx0Var.b0("h1 strong");
        String strD0 = c11VarB0 != null ? c11VarB0.d0() : null;
        String str5 = strD0 == null ? "" : strD0;
        f11 f11VarA0 = bx0Var.a0("div.row.g-3 > div");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj2;
            c11 c11VarB1 = c11Var.b0("a");
            String str6 = (c11VarB1 == null || (strH = c11VarB1.h("href")) == null || (tvShowIdFromLink = INSTANCE.getTvShowIdFromLink(strH)) == null) ? "" : tvShowIdFromLink;
            c11 c11VarB2 = c11Var.b0("h6 a");
            String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
            String str7 = strD1 == null ? "" : strD1;
            c11 c11VarB3 = c11Var.b0("img");
            if (c11VarB3 != null) {
                String strH2 = c11VarB3.h("data-src");
                xv1.c(strH2);
                if (strH2.length() <= 0) {
                    strH2 = null;
                }
                if (strH2 == null) {
                    strH2 = c11VarB3.h("src");
                }
                str3 = strH2;
            } else {
                str3 = null;
            }
            arrayList.add(new TvShow(str6, str7, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, null, false, 261884, null));
        }
        return new People(str2, str5, null, null, null, null, null, arrayList, 124, null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:37:0x012b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0138 -> B:46:0x016d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0166 -> B:45:0x016b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at java.base/java.util.HashMap.hash(HashMap.java:338)
        	at java.base/java.util.HashMap.getNode(HashMap.java:576)
        	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
        	at java.base/java.util.HashSet.contains(HashSet.java:213)
        	at jadx.core.dex.visitors.regions.maker.RegionStack.containsExit(RegionStack.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:55)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public java.lang.Object getServers(java.lang.String r21, com.streamflixreborn.streamflix.models.Video.Type r22, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r23) {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.SerienStreamProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:101:0x0202  */
    /* JADX WARN: Code duplicated, block: B:104:0x0226  */
    /* JADX WARN: Code duplicated, block: B:107:0x022d A[PHI: r0
  0x022d: PHI (r0v53 java.lang.String) = (r0v4 java.lang.String), (r0v7 java.lang.String), (r0v54 java.lang.String) binds: [B:112:0x023f, B:115:0x0249, B:105:0x022a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x0230  */
    /* JADX WARN: Code duplicated, block: B:110:0x0238  */
    /* JADX WARN: Code duplicated, block: B:111:0x023d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0241  */
    /* JADX WARN: Code duplicated, block: B:115:0x0249  */
    /* JADX WARN: Code duplicated, block: B:116:0x024e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0252  */
    /* JADX WARN: Code duplicated, block: B:123:0x0264 A[PHI: r0
  0x0264: PHI (r0v49 java.lang.String) = (r0v12 java.lang.String), (r0v52 java.lang.String) binds: [B:128:0x0276, B:121:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x0267  */
    /* JADX WARN: Code duplicated, block: B:126:0x026f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0274  */
    /* JADX WARN: Code duplicated, block: B:129:0x0278  */
    /* JADX WARN: Code duplicated, block: B:131:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0288  */
    /* JADX WARN: Code duplicated, block: B:136:0x028f  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ae A[LOOP:2: B:138:0x02aa->B:140:0x02ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:148:0x0301  */
    /* JADX WARN: Code duplicated, block: B:150:0x031c A[LOOP:5: B:149:0x031a->B:150:0x031c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x036a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0371 A[PHI: r0
  0x0371: PHI (r0v40 java.lang.String) = (r0v27 java.lang.String), (r0v41 java.lang.String) binds: [B:161:0x0383, B:154:0x036e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:157:0x0374  */
    /* JADX WARN: Code duplicated, block: B:159:0x037c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0381  */
    /* JADX WARN: Code duplicated, block: B:162:0x0385  */
    /* JADX WARN: Code duplicated, block: B:164:0x0389  */
    /* JADX WARN: Code duplicated, block: B:168:0x0393  */
    /* JADX WARN: Code duplicated, block: B:170:0x039e  */
    /* JADX WARN: Code duplicated, block: B:174:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:177:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:179:0x03de  */
    /* JADX WARN: Code duplicated, block: B:180:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:186:0x0405  */
    /* JADX WARN: Code duplicated, block: B:198:0x0430  */
    /* JADX WARN: Code duplicated, block: B:201:0x0449  */
    /* JADX WARN: Code duplicated, block: B:207:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x011e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:70:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0180  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e5  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C03921 c03921;
        SerienStreamProvider serienStreamProvider;
        String string;
        String str2;
        String str3;
        String str4;
        bx0 bx0Var;
        SerienStreamProvider serienStreamProvider2;
        String strD0;
        TvShow tvShow;
        Double rating;
        String str5;
        c11 c11VarB0;
        String strH;
        String str6;
        TvShow tvShow2;
        SerienStreamProvider serienStreamProvider3;
        Object customUrl;
        TvShow tvShow3;
        bx0 bx0Var2;
        String str7;
        double dDoubleValue;
        f11 f11VarA0;
        ArrayList arrayList;
        int size;
        int i;
        c11 c11VarB1;
        String strD1;
        c11 c11VarB2;
        String str8;
        c11 c11VarB3;
        String strD2;
        String str9;
        Integer runtime;
        f11 f11VarA1;
        ArrayList arrayList2;
        int size2;
        int i2;
        TvShow tvShow4;
        f11 f11VarA2;
        ArrayList arrayList3;
        int size3;
        int i3;
        List list;
        c11 c11VarB4;
        String strH2;
        String str10;
        String strNormalizeImageUrl;
        String strNormalizeImageUrl2;
        f11 f11VarA3;
        ArrayList arrayList4;
        int size4;
        int i4;
        Integer numK;
        int iIntValue;
        String poster;
        List<Season> seasons;
        Object next;
        List<Genre> genres;
        Double rating2;
        Calendar released;
        People people;
        String image;
        List<People> cast;
        Object next2;
        c11 c11VarB5;
        Double dG;
        String strD3;
        String str11;
        c11 c11VarB6;
        String strD4;
        String str12 = str;
        if (qj0Var instanceof C03921) {
            c03921 = (C03921) qj0Var;
            int i5 = c03921.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c03921.label = i5 - Integer.MIN_VALUE;
            } else {
                c03921 = new C03921(qj0Var);
            }
        } else {
            c03921 = new C03921(qj0Var);
        }
        C03921 c03922 = c03921;
        Object tvShow5 = c03922.result;
        tk0 tk0Var = tk0.R;
        int i6 = c03922.label;
        if (i6 == 0) {
            o56.d(tvShow5);
            SerienStreamService service2 = getService();
            c03922.L$0 = this;
            c03922.L$1 = str12;
            c03922.label = 1;
            tvShow5 = service2.getTvShow(str12, c03922);
            if (tvShow5 != tk0Var) {
                serienStreamProvider = this;
            }
            return tk0Var;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tvShow2 = (TvShow) c03922.L$4;
                str6 = (String) c03922.L$3;
                bx0Var = (bx0) c03922.L$2;
                str3 = (String) c03922.L$1;
                serienStreamProvider3 = (SerienStreamProvider) c03922.L$0;
                try {
                    o56.d(tvShow5);
                    str2 = "href";
                    try {
                        bx0Var2 = (bx0) tvShow5;
                        String str13 = str6;
                        tvShow3 = tvShow2;
                        str4 = str13;
                    } catch (Exception unused) {
                        String str14 = str6;
                        tvShow3 = tvShow2;
                        str4 = str14;
                        bx0Var2 = null;
                    }
                } catch (Exception unused2) {
                    str2 = "href";
                    String str15 = str6;
                    tvShow3 = tvShow2;
                    str4 = str15;
                    bx0Var2 = null;
                    serienStreamProvider2 = serienStreamProvider3;
                    if (bx0Var2 != null) {
                        c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                        if (c11VarB5 != null) {
                            dG = null;
                        } else {
                            dG = null;
                        }
                        if (dG == null) {
                            str5 = str4;
                            tvShow = tvShow3;
                            str7 = str3;
                            dDoubleValue = 0.0d;
                        }
                        f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                        xv1.e(f11VarA0, "select(...)");
                        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                        size = f11VarA0.size();
                        i = 0;
                        while (i < size) {
                            Object obj = f11VarA0.get(i);
                            i++;
                            c11 c11Var = (c11) obj;
                            String strD5 = c11Var.d0();
                            if (tvShow != null) {
                                people = null;
                            } else {
                                people = null;
                            }
                            SerienStreamProvider serienStreamProvider4 = INSTANCE;
                            String strH3 = c11Var.h(str2);
                            xv1.e(strH3, "attr(...)");
                            String tvShowIdFromLink = serienStreamProvider4.getTvShowIdFromLink(strH3);
                            xv1.c(strD5);
                            if (people != null) {
                                image = people.getImage();
                            } else {
                                image = null;
                            }
                            arrayList.add(new People(tvShowIdFromLink, strD5, image, null, null, null, null, null, 248, null));
                        }
                        if (tvShow != null) {
                            c11VarB1 = bx0Var.b0("span.description-text");
                            if (c11VarB1 != null) {
                                strD1 = c11VarB1.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 != null) {
                                str8 = strD1;
                            } else {
                                c11VarB2 = bx0Var.b0("div.series-description p");
                                if (c11VarB2 != null) {
                                    strD1 = c11VarB2.d0();
                                    str8 = strD1;
                                } else {
                                    str8 = null;
                                }
                            }
                        } else {
                            c11VarB1 = bx0Var.b0("span.description-text");
                            if (c11VarB1 != null) {
                                strD1 = c11VarB1.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 != null) {
                                str8 = strD1;
                            } else {
                                c11VarB2 = bx0Var.b0("div.series-description p");
                                if (c11VarB2 != null) {
                                    strD1 = c11VarB2.d0();
                                    str8 = strD1;
                                } else {
                                    str8 = null;
                                }
                            }
                        }
                        if (tvShow != null) {
                            c11VarB3 = bx0Var.b0("a.small.text-muted");
                            if (c11VarB3 != null) {
                                strD2 = c11VarB3.d0();
                            } else {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                str9 = "";
                            } else {
                                str9 = strD2;
                            }
                        } else {
                            c11VarB3 = bx0Var.b0("a.small.text-muted");
                            if (c11VarB3 != null) {
                                strD2 = c11VarB3.d0();
                            } else {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                str9 = "";
                            } else {
                                str9 = strD2;
                            }
                        }
                        if (tvShow != null) {
                            dDoubleValue = rating2.doubleValue();
                        }
                        if (tvShow != null) {
                            runtime = tvShow.getRuntime();
                        } else {
                            runtime = null;
                        }
                        f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                        xv1.e(f11VarA1, "select(...)");
                        arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                        size2 = f11VarA1.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = f11VarA1.get(i2);
                            i2++;
                            c11 c11Var2 = (c11) obj2;
                            f11 f11Var = f11VarA1;
                            SerienStreamProvider serienStreamProvider5 = INSTANCE;
                            TvShow tvShow6 = tvShow;
                            String strH4 = c11Var2.h(str2);
                            xv1.e(strH4, "attr(...)");
                            String tvShowIdFromLink2 = serienStreamProvider5.getTvShowIdFromLink(strH4);
                            String strD6 = c11Var2.d0();
                            xv1.e(strD6, "text(...)");
                            arrayList2.add(new People(tvShowIdFromLink2, strD6, null, null, null, null, null, null, 252, null));
                            f11VarA1 = f11Var;
                            tvShow = tvShow6;
                        }
                        tvShow4 = tvShow;
                        if (tvShow4 != null) {
                            f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                            size3 = f11VarA2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = f11VarA2.get(i3);
                                i3++;
                                c11 c11Var3 = (c11) obj3;
                                f11 f11Var2 = f11VarA2;
                                String strD7 = c11Var3.d0();
                                xv1.e(strD7, "text(...)");
                                ArrayList arrayList5 = arrayList2;
                                Locale locale = Locale.getDefault();
                                xv1.e(locale, "getDefault(...)");
                                String lowerCase = strD7.toLowerCase(locale);
                                xv1.e(lowerCase, "toLowerCase(...)");
                                String strD8 = c11Var3.d0();
                                xv1.e(strD8, "text(...)");
                                arrayList3.add(new Genre(lowerCase, strD8, null, 4, null));
                                f11VarA2 = f11Var2;
                                arrayList2 = arrayList5;
                                arrayList = arrayList;
                            }
                            list = arrayList3;
                        } else {
                            f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                            size3 = f11VarA2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj4 = f11VarA2.get(i3);
                                i3++;
                                c11 c11Var4 = (c11) obj4;
                                f11 f11Var3 = f11VarA2;
                                String strD9 = c11Var4.d0();
                                xv1.e(strD9, "text(...)");
                                ArrayList arrayList6 = arrayList2;
                                Locale locale2 = Locale.getDefault();
                                xv1.e(locale2, "getDefault(...)");
                                String lowerCase2 = strD9.toLowerCase(locale2);
                                xv1.e(lowerCase2, "toLowerCase(...)");
                                String strD10 = c11Var4.d0();
                                xv1.e(strD10, "text(...)");
                                arrayList3.add(new Genre(lowerCase2, strD10, null, 4, null));
                                f11VarA2 = f11Var3;
                                arrayList2 = arrayList6;
                                arrayList = arrayList;
                            }
                            list = arrayList3;
                        }
                        ArrayList arrayList7 = arrayList2;
                        ArrayList arrayList8 = arrayList;
                        if (tvShow4 != null) {
                            c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                            if (c11VarB4 != null) {
                                strH2 = c11VarB4.h(str2);
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                str10 = "";
                            } else {
                                str10 = strH2;
                            }
                        } else {
                            c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                            if (c11VarB4 != null) {
                                strH2 = c11VarB4.h(str2);
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                str10 = "";
                            } else {
                                str10 = strH2;
                            }
                        }
                        if (tvShow4 != null) {
                            strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                        } else {
                            strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                        }
                        String str16 = strNormalizeImageUrl;
                        if (tvShow4 != null) {
                            strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                        } else {
                            strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                        }
                        String str17 = strNormalizeImageUrl2;
                        f11VarA3 = bx0Var.a0("#season-nav ul li a");
                        xv1.e(f11VarA3, "select(...)");
                        arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                        size4 = f11VarA3.size();
                        i4 = 0;
                        while (i4 < size4) {
                            Object obj5 = f11VarA3.get(i4);
                            i4++;
                            c11 c11Var5 = (c11) obj5;
                            String strM = t00.m(c11Var5, "text(...)");
                            numK = j24.k(strM);
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            SerienStreamProvider serienStreamProvider6 = INSTANCE;
                            String strH5 = c11Var5.h(str2);
                            xv1.e(strH5, "attr(...)");
                            String seasonIdFromLink = serienStreamProvider6.getSeasonIdFromLink(strH5);
                            String strL = strM.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                            if (tvShow4 != null) {
                                poster = null;
                            } else {
                                poster = null;
                            }
                            arrayList4.add(new Season(seasonIdFromLink, iIntValue, strL, poster, null, null, 48, null));
                        }
                        return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str16, str17, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList7, arrayList8, null, false, 198720, null);
                    }
                    c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                    if (c11VarB5 != null) {
                        dG = null;
                    } else {
                        dG = null;
                    }
                    if (dG == null) {
                        str5 = str4;
                        tvShow = tvShow3;
                        str7 = str3;
                        dDoubleValue = 0.0d;
                    }
                    f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                    size = f11VarA0.size();
                    i = 0;
                    while (i < size) {
                        Object obj6 = f11VarA0.get(i);
                        i++;
                        c11 c11Var6 = (c11) obj6;
                        String strD11 = c11Var6.d0();
                        if (tvShow != null) {
                            people = null;
                        } else {
                            people = null;
                        }
                        SerienStreamProvider serienStreamProvider7 = INSTANCE;
                        String strH6 = c11Var6.h(str2);
                        xv1.e(strH6, "attr(...)");
                        String tvShowIdFromLink3 = serienStreamProvider7.getTvShowIdFromLink(strH6);
                        xv1.c(strD11);
                        if (people != null) {
                            image = people.getImage();
                        } else {
                            image = null;
                        }
                        arrayList.add(new People(tvShowIdFromLink3, strD11, image, null, null, null, null, null, 248, null));
                    }
                    if (tvShow != null) {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    } else {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    }
                    if (tvShow != null) {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    } else {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    }
                    if (tvShow != null) {
                        dDoubleValue = rating2.doubleValue();
                    }
                    if (tvShow != null) {
                        runtime = tvShow.getRuntime();
                    } else {
                        runtime = null;
                    }
                    f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                    xv1.e(f11VarA1, "select(...)");
                    arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                    size2 = f11VarA1.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj7 = f11VarA1.get(i2);
                        i2++;
                        c11 c11Var7 = (c11) obj7;
                        f11 f11Var4 = f11VarA1;
                        SerienStreamProvider serienStreamProvider8 = INSTANCE;
                        TvShow tvShow7 = tvShow;
                        String strH7 = c11Var7.h(str2);
                        xv1.e(strH7, "attr(...)");
                        String tvShowIdFromLink4 = serienStreamProvider8.getTvShowIdFromLink(strH7);
                        String strD12 = c11Var7.d0();
                        xv1.e(strD12, "text(...)");
                        arrayList2.add(new People(tvShowIdFromLink4, strD12, null, null, null, null, null, null, 252, null));
                        f11VarA1 = f11Var4;
                        tvShow = tvShow7;
                    }
                    tvShow4 = tvShow;
                    if (tvShow4 != null) {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj8 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var8 = (c11) obj8;
                            f11 f11Var5 = f11VarA2;
                            String strD13 = c11Var8.d0();
                            xv1.e(strD13, "text(...)");
                            ArrayList arrayList9 = arrayList2;
                            Locale locale3 = Locale.getDefault();
                            xv1.e(locale3, "getDefault(...)");
                            String lowerCase3 = strD13.toLowerCase(locale3);
                            xv1.e(lowerCase3, "toLowerCase(...)");
                            String strD14 = c11Var8.d0();
                            xv1.e(strD14, "text(...)");
                            arrayList3.add(new Genre(lowerCase3, strD14, null, 4, null));
                            f11VarA2 = f11Var5;
                            arrayList2 = arrayList9;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    } else {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj9 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var9 = (c11) obj9;
                            f11 f11Var6 = f11VarA2;
                            String strD15 = c11Var9.d0();
                            xv1.e(strD15, "text(...)");
                            ArrayList arrayList10 = arrayList2;
                            Locale locale4 = Locale.getDefault();
                            xv1.e(locale4, "getDefault(...)");
                            String lowerCase4 = strD15.toLowerCase(locale4);
                            xv1.e(lowerCase4, "toLowerCase(...)");
                            String strD16 = c11Var9.d0();
                            xv1.e(strD16, "text(...)");
                            arrayList3.add(new Genre(lowerCase4, strD16, null, 4, null));
                            f11VarA2 = f11Var6;
                            arrayList2 = arrayList10;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    }
                    ArrayList arrayList11 = arrayList2;
                    ArrayList arrayList12 = arrayList;
                    if (tvShow4 != null) {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    } else {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    }
                    if (tvShow4 != null) {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    } else {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    }
                    String str18 = strNormalizeImageUrl;
                    if (tvShow4 != null) {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    } else {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    }
                    String str19 = strNormalizeImageUrl2;
                    f11VarA3 = bx0Var.a0("#season-nav ul li a");
                    xv1.e(f11VarA3, "select(...)");
                    arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                    size4 = f11VarA3.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj10 = f11VarA3.get(i4);
                        i4++;
                        c11 c11Var10 = (c11) obj10;
                        String strM2 = t00.m(c11Var10, "text(...)");
                        numK = j24.k(strM2);
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        SerienStreamProvider serienStreamProvider9 = INSTANCE;
                        String strH8 = c11Var10.h(str2);
                        xv1.e(strH8, "attr(...)");
                        String seasonIdFromLink2 = serienStreamProvider9.getSeasonIdFromLink(strH8);
                        String strL2 = strM2.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                        if (tvShow4 != null) {
                            poster = null;
                        } else {
                            poster = null;
                        }
                        arrayList4.add(new Season(seasonIdFromLink2, iIntValue, strL2, poster, null, null, 48, null));
                    }
                    return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str18, str19, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList11, arrayList12, null, false, 198720, null);
                    dDoubleValue = dG.doubleValue();
                    str5 = str4;
                    tvShow = tvShow3;
                    str7 = str3;
                    f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                    size = f11VarA0.size();
                    i = 0;
                    while (i < size) {
                        Object obj11 = f11VarA0.get(i);
                        i++;
                        c11 c11Var11 = (c11) obj11;
                        String strD17 = c11Var11.d0();
                        if (tvShow != null) {
                            people = null;
                        } else {
                            people = null;
                        }
                        SerienStreamProvider serienStreamProvider10 = INSTANCE;
                        String strH9 = c11Var11.h(str2);
                        xv1.e(strH9, "attr(...)");
                        String tvShowIdFromLink5 = serienStreamProvider10.getTvShowIdFromLink(strH9);
                        xv1.c(strD17);
                        if (people != null) {
                            image = people.getImage();
                        } else {
                            image = null;
                        }
                        arrayList.add(new People(tvShowIdFromLink5, strD17, image, null, null, null, null, null, 248, null));
                    }
                    if (tvShow != null) {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    } else {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    }
                    if (tvShow != null) {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    } else {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    }
                    if (tvShow != null) {
                        dDoubleValue = rating2.doubleValue();
                    }
                    if (tvShow != null) {
                        runtime = tvShow.getRuntime();
                    } else {
                        runtime = null;
                    }
                    f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                    xv1.e(f11VarA1, "select(...)");
                    arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                    size2 = f11VarA1.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj12 = f11VarA1.get(i2);
                        i2++;
                        c11 c11Var12 = (c11) obj12;
                        f11 f11Var7 = f11VarA1;
                        SerienStreamProvider serienStreamProvider11 = INSTANCE;
                        TvShow tvShow8 = tvShow;
                        String strH10 = c11Var12.h(str2);
                        xv1.e(strH10, "attr(...)");
                        String tvShowIdFromLink6 = serienStreamProvider11.getTvShowIdFromLink(strH10);
                        String strD18 = c11Var12.d0();
                        xv1.e(strD18, "text(...)");
                        arrayList2.add(new People(tvShowIdFromLink6, strD18, null, null, null, null, null, null, 252, null));
                        f11VarA1 = f11Var7;
                        tvShow = tvShow8;
                    }
                    tvShow4 = tvShow;
                    if (tvShow4 != null) {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj13 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var13 = (c11) obj13;
                            f11 f11Var8 = f11VarA2;
                            String strD19 = c11Var13.d0();
                            xv1.e(strD19, "text(...)");
                            ArrayList arrayList13 = arrayList2;
                            Locale locale5 = Locale.getDefault();
                            xv1.e(locale5, "getDefault(...)");
                            String lowerCase5 = strD19.toLowerCase(locale5);
                            xv1.e(lowerCase5, "toLowerCase(...)");
                            String strD110 = c11Var13.d0();
                            xv1.e(strD110, "text(...)");
                            arrayList3.add(new Genre(lowerCase5, strD110, null, 4, null));
                            f11VarA2 = f11Var8;
                            arrayList2 = arrayList13;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    } else {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj14 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var14 = (c11) obj14;
                            f11 f11Var9 = f11VarA2;
                            String strD111 = c11Var14.d0();
                            xv1.e(strD111, "text(...)");
                            ArrayList arrayList14 = arrayList2;
                            Locale locale6 = Locale.getDefault();
                            xv1.e(locale6, "getDefault(...)");
                            String lowerCase6 = strD111.toLowerCase(locale6);
                            xv1.e(lowerCase6, "toLowerCase(...)");
                            String strD112 = c11Var14.d0();
                            xv1.e(strD112, "text(...)");
                            arrayList3.add(new Genre(lowerCase6, strD112, null, 4, null));
                            f11VarA2 = f11Var9;
                            arrayList2 = arrayList14;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    }
                    ArrayList arrayList15 = arrayList2;
                    ArrayList arrayList16 = arrayList;
                    if (tvShow4 != null) {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    } else {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    }
                    if (tvShow4 != null) {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    } else {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    }
                    String str110 = strNormalizeImageUrl;
                    if (tvShow4 != null) {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    } else {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    }
                    String str111 = strNormalizeImageUrl2;
                    f11VarA3 = bx0Var.a0("#season-nav ul li a");
                    xv1.e(f11VarA3, "select(...)");
                    arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                    size4 = f11VarA3.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj15 = f11VarA3.get(i4);
                        i4++;
                        c11 c11Var15 = (c11) obj15;
                        String strM3 = t00.m(c11Var15, "text(...)");
                        numK = j24.k(strM3);
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        SerienStreamProvider serienStreamProvider12 = INSTANCE;
                        String strH11 = c11Var15.h(str2);
                        xv1.e(strH11, "attr(...)");
                        String seasonIdFromLink3 = serienStreamProvider12.getSeasonIdFromLink(strH11);
                        String strL3 = strM3.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                        if (tvShow4 != null) {
                            poster = null;
                        } else {
                            poster = null;
                        }
                        arrayList4.add(new Season(seasonIdFromLink3, iIntValue, strL3, poster, null, null, 48, null));
                    }
                    return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str110, str111, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList15, arrayList16, null, false, 198720, null);
                }
                serienStreamProvider2 = serienStreamProvider3;
                if (bx0Var2 != null || (c11VarB6 = bx0Var2.b0("div[data-testid='hero-rating-bar__aggregate-rating__score'] span")) == null || (strD4 = c11VarB6.d0()) == null || (dG = i24.g(strD4)) == null) {
                    c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                    if (c11VarB5 != null || (strD3 = c11VarB5.d0()) == null || (str11 = (String) ic0.V(c24.a0(strD3, new String[]{" "}, 0, 6))) == null) {
                        dG = null;
                    } else {
                        dG = i24.g(str11);
                    }
                    if (dG == null) {
                        str5 = str4;
                        tvShow = tvShow3;
                        str7 = str3;
                        dDoubleValue = 0.0d;
                    }
                    f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                    size = f11VarA0.size();
                    i = 0;
                    while (i < size) {
                        Object obj16 = f11VarA0.get(i);
                        i++;
                        c11 c11Var16 = (c11) obj16;
                        String strD113 = c11Var16.d0();
                        if (tvShow != null || (cast = tvShow.getCast()) == null) {
                            people = null;
                        } else {
                            Iterator<T> it = cast.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                            } while (!k24.n(((People) next2).getName(), strD113));
                            people = (People) next2;
                        }
                        SerienStreamProvider serienStreamProvider13 = INSTANCE;
                        String strH12 = c11Var16.h(str2);
                        xv1.e(strH12, "attr(...)");
                        String tvShowIdFromLink7 = serienStreamProvider13.getTvShowIdFromLink(strH12);
                        xv1.c(strD113);
                        if (people != null) {
                            image = people.getImage();
                        } else {
                            image = null;
                        }
                        arrayList.add(new People(tvShowIdFromLink7, strD113, image, null, null, null, null, null, 248, null));
                    }
                    if (tvShow != null || (strD1 = tvShow.getOverview()) == null) {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    } else {
                        str8 = strD1;
                    }
                    if (tvShow != null || (released = tvShow.getReleased()) == null || (strD2 = String.valueOf(released.get(1))) == null) {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    } else {
                        str9 = strD2;
                    }
                    if (tvShow != null && (rating2 = tvShow.getRating()) != null) {
                        dDoubleValue = rating2.doubleValue();
                    }
                    if (tvShow != null) {
                        runtime = tvShow.getRuntime();
                    } else {
                        runtime = null;
                    }
                    f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                    xv1.e(f11VarA1, "select(...)");
                    arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                    size2 = f11VarA1.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj17 = f11VarA1.get(i2);
                        i2++;
                        c11 c11Var17 = (c11) obj17;
                        f11 f11Var10 = f11VarA1;
                        SerienStreamProvider serienStreamProvider14 = INSTANCE;
                        TvShow tvShow9 = tvShow;
                        String strH13 = c11Var17.h(str2);
                        xv1.e(strH13, "attr(...)");
                        String tvShowIdFromLink8 = serienStreamProvider14.getTvShowIdFromLink(strH13);
                        String strD114 = c11Var17.d0();
                        xv1.e(strD114, "text(...)");
                        arrayList2.add(new People(tvShowIdFromLink8, strD114, null, null, null, null, null, null, 252, null));
                        f11VarA1 = f11Var10;
                        tvShow = tvShow9;
                    }
                    tvShow4 = tvShow;
                    if (tvShow4 != null || (genres = tvShow4.getGenres()) == null) {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj18 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var18 = (c11) obj18;
                            f11 f11Var11 = f11VarA2;
                            String strD115 = c11Var18.d0();
                            xv1.e(strD115, "text(...)");
                            ArrayList arrayList17 = arrayList2;
                            Locale locale7 = Locale.getDefault();
                            xv1.e(locale7, "getDefault(...)");
                            String lowerCase7 = strD115.toLowerCase(locale7);
                            xv1.e(lowerCase7, "toLowerCase(...)");
                            String strD116 = c11Var18.d0();
                            xv1.e(strD116, "text(...)");
                            arrayList3.add(new Genre(lowerCase7, strD116, null, 4, null));
                            f11VarA2 = f11Var11;
                            arrayList2 = arrayList17;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    } else {
                        list = genres;
                    }
                    ArrayList arrayList18 = arrayList2;
                    ArrayList arrayList19 = arrayList;
                    if (tvShow4 != null || (strH2 = tvShow4.getTrailer()) == null) {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    } else {
                        str10 = strH2;
                    }
                    if (tvShow4 != null || (strNormalizeImageUrl = tvShow4.getPoster()) == null) {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    }
                    String str112 = strNormalizeImageUrl;
                    if (tvShow4 != null || (strNormalizeImageUrl2 = tvShow4.getBanner()) == null) {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    }
                    String str113 = strNormalizeImageUrl2;
                    f11VarA3 = bx0Var.a0("#season-nav ul li a");
                    xv1.e(f11VarA3, "select(...)");
                    arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                    size4 = f11VarA3.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj19 = f11VarA3.get(i4);
                        i4++;
                        c11 c11Var19 = (c11) obj19;
                        String strM4 = t00.m(c11Var19, "text(...)");
                        numK = j24.k(strM4);
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        SerienStreamProvider serienStreamProvider15 = INSTANCE;
                        String strH14 = c11Var19.h(str2);
                        xv1.e(strH14, "attr(...)");
                        String seasonIdFromLink4 = serienStreamProvider15.getSeasonIdFromLink(strH14);
                        String strL4 = strM4.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                        if (tvShow4 != null || (seasons = tvShow4.getSeasons()) == null) {
                            poster = null;
                        } else {
                            Iterator<T> it2 = seasons.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((Season) next).getNumber() != iIntValue);
                            Season season = (Season) next;
                            if (season != null) {
                                poster = season.getPoster();
                            } else {
                                poster = null;
                            }
                        }
                        arrayList4.add(new Season(seasonIdFromLink4, iIntValue, strL4, poster, null, null, 48, null));
                    }
                    return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str112, str113, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList18, arrayList19, null, false, 198720, null);
                }
                dDoubleValue = dG.doubleValue();
                str5 = str4;
                tvShow = tvShow3;
                str7 = str3;
                f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i = 0;
                while (i < size) {
                    Object obj110 = f11VarA0.get(i);
                    i++;
                    c11 c11Var110 = (c11) obj110;
                    String strD117 = c11Var110.d0();
                    if (tvShow != null) {
                        people = null;
                    } else {
                        people = null;
                    }
                    SerienStreamProvider serienStreamProvider16 = INSTANCE;
                    String strH15 = c11Var110.h(str2);
                    xv1.e(strH15, "attr(...)");
                    String tvShowIdFromLink9 = serienStreamProvider16.getTvShowIdFromLink(strH15);
                    xv1.c(strD117);
                    if (people != null) {
                        image = people.getImage();
                    } else {
                        image = null;
                    }
                    arrayList.add(new People(tvShowIdFromLink9, strD117, image, null, null, null, null, null, 248, null));
                }
                if (tvShow != null) {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                } else {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                }
                if (tvShow != null) {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                } else {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                }
                if (tvShow != null) {
                    dDoubleValue = rating2.doubleValue();
                }
                if (tvShow != null) {
                    runtime = tvShow.getRuntime();
                } else {
                    runtime = null;
                }
                f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                xv1.e(f11VarA1, "select(...)");
                arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                size2 = f11VarA1.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj111 = f11VarA1.get(i2);
                    i2++;
                    c11 c11Var111 = (c11) obj111;
                    f11 f11Var12 = f11VarA1;
                    SerienStreamProvider serienStreamProvider17 = INSTANCE;
                    TvShow tvShow10 = tvShow;
                    String strH16 = c11Var111.h(str2);
                    xv1.e(strH16, "attr(...)");
                    String tvShowIdFromLink10 = serienStreamProvider17.getTvShowIdFromLink(strH16);
                    String strD118 = c11Var111.d0();
                    xv1.e(strD118, "text(...)");
                    arrayList2.add(new People(tvShowIdFromLink10, strD118, null, null, null, null, null, null, 252, null));
                    f11VarA1 = f11Var12;
                    tvShow = tvShow10;
                }
                tvShow4 = tvShow;
                if (tvShow4 != null) {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj112 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var112 = (c11) obj112;
                        f11 f11Var13 = f11VarA2;
                        String strD119 = c11Var112.d0();
                        xv1.e(strD119, "text(...)");
                        ArrayList arrayList110 = arrayList2;
                        Locale locale8 = Locale.getDefault();
                        xv1.e(locale8, "getDefault(...)");
                        String lowerCase8 = strD119.toLowerCase(locale8);
                        xv1.e(lowerCase8, "toLowerCase(...)");
                        String strD1110 = c11Var112.d0();
                        xv1.e(strD1110, "text(...)");
                        arrayList3.add(new Genre(lowerCase8, strD1110, null, 4, null));
                        f11VarA2 = f11Var13;
                        arrayList2 = arrayList110;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                } else {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj113 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var113 = (c11) obj113;
                        f11 f11Var14 = f11VarA2;
                        String strD1111 = c11Var113.d0();
                        xv1.e(strD1111, "text(...)");
                        ArrayList arrayList111 = arrayList2;
                        Locale locale9 = Locale.getDefault();
                        xv1.e(locale9, "getDefault(...)");
                        String lowerCase9 = strD1111.toLowerCase(locale9);
                        xv1.e(lowerCase9, "toLowerCase(...)");
                        String strD1112 = c11Var113.d0();
                        xv1.e(strD1112, "text(...)");
                        arrayList3.add(new Genre(lowerCase9, strD1112, null, 4, null));
                        f11VarA2 = f11Var14;
                        arrayList2 = arrayList111;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                }
                ArrayList arrayList112 = arrayList2;
                ArrayList arrayList113 = arrayList;
                if (tvShow4 != null) {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                } else {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                }
                if (tvShow4 != null) {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                } else {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                }
                String str114 = strNormalizeImageUrl;
                if (tvShow4 != null) {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                } else {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                }
                String str115 = strNormalizeImageUrl2;
                f11VarA3 = bx0Var.a0("#season-nav ul li a");
                xv1.e(f11VarA3, "select(...)");
                arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                size4 = f11VarA3.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj114 = f11VarA3.get(i4);
                    i4++;
                    c11 c11Var114 = (c11) obj114;
                    String strM5 = t00.m(c11Var114, "text(...)");
                    numK = j24.k(strM5);
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    SerienStreamProvider serienStreamProvider18 = INSTANCE;
                    String strH17 = c11Var114.h(str2);
                    xv1.e(strH17, "attr(...)");
                    String seasonIdFromLink5 = serienStreamProvider18.getSeasonIdFromLink(strH17);
                    String strL5 = strM5.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                    if (tvShow4 != null) {
                        poster = null;
                    } else {
                        poster = null;
                    }
                    arrayList4.add(new Season(seasonIdFromLink5, iIntValue, strL5, poster, null, null, 48, null));
                }
                return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str114, str115, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList112, arrayList113, null, false, 198720, null);
            }
            str4 = (String) c03922.L$3;
            bx0Var = (bx0) c03922.L$2;
            str3 = (String) c03922.L$1;
            serienStreamProvider2 = (SerienStreamProvider) c03922.L$0;
            o56.d(tvShow5);
            str2 = "href";
            tvShow = (TvShow) tvShow5;
            if (tvShow != null) {
                rating = tvShow.getRating();
            } else {
                rating = null;
            }
            if (rating == null) {
                c11VarB0 = bx0Var.b0("a[href*='imdb.com']");
                if (c11VarB0 != null) {
                    strH = c11VarB0.h(str2);
                } else {
                    strH = null;
                }
                if (strH == null) {
                    strH = "";
                }
                if (strH.length() > 0) {
                    try {
                        SerienStreamService service3 = serienStreamProvider2.getService();
                        c03922.L$0 = serienStreamProvider2;
                        c03922.L$1 = str3;
                        c03922.L$2 = bx0Var;
                        c03922.L$3 = str4;
                        c03922.L$4 = tvShow;
                        c03922.label = 3;
                        customUrl = service3.getCustomUrl(strH, c03922);
                        if (customUrl != tk0Var) {
                            str6 = str4;
                            tvShow2 = tvShow;
                            tvShow5 = customUrl;
                            serienStreamProvider3 = serienStreamProvider2;
                            bx0Var2 = (bx0) tvShow5;
                            String str116 = str6;
                            tvShow3 = tvShow2;
                            str4 = str116;
                            serienStreamProvider2 = serienStreamProvider3;
                        }
                        return tk0Var;
                    } catch (Exception unused3) {
                        str6 = str4;
                        tvShow2 = tvShow;
                        serienStreamProvider3 = serienStreamProvider2;
                        String str117 = str6;
                        tvShow3 = tvShow2;
                        str4 = str117;
                        bx0Var2 = null;
                        serienStreamProvider2 = serienStreamProvider3;
                        if (bx0Var2 != null) {
                            c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                            if (c11VarB5 != null) {
                                dG = null;
                            } else {
                                dG = null;
                            }
                            if (dG == null) {
                                str5 = str4;
                                tvShow = tvShow3;
                                str7 = str3;
                                dDoubleValue = 0.0d;
                            }
                            f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                            xv1.e(f11VarA0, "select(...)");
                            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                            size = f11VarA0.size();
                            i = 0;
                            while (i < size) {
                                Object obj115 = f11VarA0.get(i);
                                i++;
                                c11 c11Var115 = (c11) obj115;
                                String strD1113 = c11Var115.d0();
                                if (tvShow != null) {
                                    people = null;
                                } else {
                                    people = null;
                                }
                                SerienStreamProvider serienStreamProvider19 = INSTANCE;
                                String strH18 = c11Var115.h(str2);
                                xv1.e(strH18, "attr(...)");
                                String tvShowIdFromLink11 = serienStreamProvider19.getTvShowIdFromLink(strH18);
                                xv1.c(strD1113);
                                if (people != null) {
                                    image = people.getImage();
                                } else {
                                    image = null;
                                }
                                arrayList.add(new People(tvShowIdFromLink11, strD1113, image, null, null, null, null, null, 248, null));
                            }
                            if (tvShow != null) {
                                c11VarB1 = bx0Var.b0("span.description-text");
                                if (c11VarB1 != null) {
                                    strD1 = c11VarB1.d0();
                                } else {
                                    strD1 = null;
                                }
                                if (strD1 != null) {
                                    str8 = strD1;
                                } else {
                                    c11VarB2 = bx0Var.b0("div.series-description p");
                                    if (c11VarB2 != null) {
                                        strD1 = c11VarB2.d0();
                                        str8 = strD1;
                                    } else {
                                        str8 = null;
                                    }
                                }
                            } else {
                                c11VarB1 = bx0Var.b0("span.description-text");
                                if (c11VarB1 != null) {
                                    strD1 = c11VarB1.d0();
                                } else {
                                    strD1 = null;
                                }
                                if (strD1 != null) {
                                    str8 = strD1;
                                } else {
                                    c11VarB2 = bx0Var.b0("div.series-description p");
                                    if (c11VarB2 != null) {
                                        strD1 = c11VarB2.d0();
                                        str8 = strD1;
                                    } else {
                                        str8 = null;
                                    }
                                }
                            }
                            if (tvShow != null) {
                                c11VarB3 = bx0Var.b0("a.small.text-muted");
                                if (c11VarB3 != null) {
                                    strD2 = c11VarB3.d0();
                                } else {
                                    strD2 = null;
                                }
                                if (strD2 == null) {
                                    str9 = "";
                                } else {
                                    str9 = strD2;
                                }
                            } else {
                                c11VarB3 = bx0Var.b0("a.small.text-muted");
                                if (c11VarB3 != null) {
                                    strD2 = c11VarB3.d0();
                                } else {
                                    strD2 = null;
                                }
                                if (strD2 == null) {
                                    str9 = "";
                                } else {
                                    str9 = strD2;
                                }
                            }
                            if (tvShow != null) {
                                dDoubleValue = rating2.doubleValue();
                            }
                            if (tvShow != null) {
                                runtime = tvShow.getRuntime();
                            } else {
                                runtime = null;
                            }
                            f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                            xv1.e(f11VarA1, "select(...)");
                            arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                            size2 = f11VarA1.size();
                            i2 = 0;
                            while (i2 < size2) {
                                Object obj116 = f11VarA1.get(i2);
                                i2++;
                                c11 c11Var116 = (c11) obj116;
                                f11 f11Var15 = f11VarA1;
                                SerienStreamProvider serienStreamProvider110 = INSTANCE;
                                TvShow tvShow11 = tvShow;
                                String strH19 = c11Var116.h(str2);
                                xv1.e(strH19, "attr(...)");
                                String tvShowIdFromLink12 = serienStreamProvider110.getTvShowIdFromLink(strH19);
                                String strD1114 = c11Var116.d0();
                                xv1.e(strD1114, "text(...)");
                                arrayList2.add(new People(tvShowIdFromLink12, strD1114, null, null, null, null, null, null, 252, null));
                                f11VarA1 = f11Var15;
                                tvShow = tvShow11;
                            }
                            tvShow4 = tvShow;
                            if (tvShow4 != null) {
                                f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                                xv1.e(f11VarA2, "select(...)");
                                arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                                size3 = f11VarA2.size();
                                i3 = 0;
                                while (i3 < size3) {
                                    Object obj117 = f11VarA2.get(i3);
                                    i3++;
                                    c11 c11Var117 = (c11) obj117;
                                    f11 f11Var16 = f11VarA2;
                                    String strD1115 = c11Var117.d0();
                                    xv1.e(strD1115, "text(...)");
                                    ArrayList arrayList114 = arrayList2;
                                    Locale locale10 = Locale.getDefault();
                                    xv1.e(locale10, "getDefault(...)");
                                    String lowerCase10 = strD1115.toLowerCase(locale10);
                                    xv1.e(lowerCase10, "toLowerCase(...)");
                                    String strD1116 = c11Var117.d0();
                                    xv1.e(strD1116, "text(...)");
                                    arrayList3.add(new Genre(lowerCase10, strD1116, null, 4, null));
                                    f11VarA2 = f11Var16;
                                    arrayList2 = arrayList114;
                                    arrayList = arrayList;
                                }
                                list = arrayList3;
                            } else {
                                f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                                xv1.e(f11VarA2, "select(...)");
                                arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                                size3 = f11VarA2.size();
                                i3 = 0;
                                while (i3 < size3) {
                                    Object obj118 = f11VarA2.get(i3);
                                    i3++;
                                    c11 c11Var118 = (c11) obj118;
                                    f11 f11Var17 = f11VarA2;
                                    String strD1117 = c11Var118.d0();
                                    xv1.e(strD1117, "text(...)");
                                    ArrayList arrayList115 = arrayList2;
                                    Locale locale11 = Locale.getDefault();
                                    xv1.e(locale11, "getDefault(...)");
                                    String lowerCase11 = strD1117.toLowerCase(locale11);
                                    xv1.e(lowerCase11, "toLowerCase(...)");
                                    String strD1118 = c11Var118.d0();
                                    xv1.e(strD1118, "text(...)");
                                    arrayList3.add(new Genre(lowerCase11, strD1118, null, 4, null));
                                    f11VarA2 = f11Var17;
                                    arrayList2 = arrayList115;
                                    arrayList = arrayList;
                                }
                                list = arrayList3;
                            }
                            ArrayList arrayList116 = arrayList2;
                            ArrayList arrayList117 = arrayList;
                            if (tvShow4 != null) {
                                c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                                if (c11VarB4 != null) {
                                    strH2 = c11VarB4.h(str2);
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 == null) {
                                    str10 = "";
                                } else {
                                    str10 = strH2;
                                }
                            } else {
                                c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                                if (c11VarB4 != null) {
                                    strH2 = c11VarB4.h(str2);
                                } else {
                                    strH2 = null;
                                }
                                if (strH2 == null) {
                                    str10 = "";
                                } else {
                                    str10 = strH2;
                                }
                            }
                            if (tvShow4 != null) {
                                strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                            } else {
                                strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                            }
                            String str118 = strNormalizeImageUrl;
                            if (tvShow4 != null) {
                                strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                            } else {
                                strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                            }
                            String str119 = strNormalizeImageUrl2;
                            f11VarA3 = bx0Var.a0("#season-nav ul li a");
                            xv1.e(f11VarA3, "select(...)");
                            arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                            size4 = f11VarA3.size();
                            i4 = 0;
                            while (i4 < size4) {
                                Object obj119 = f11VarA3.get(i4);
                                i4++;
                                c11 c11Var119 = (c11) obj119;
                                String strM6 = t00.m(c11Var119, "text(...)");
                                numK = j24.k(strM6);
                                if (numK != null) {
                                    iIntValue = numK.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                SerienStreamProvider serienStreamProvider111 = INSTANCE;
                                String strH110 = c11Var119.h(str2);
                                xv1.e(strH110, "attr(...)");
                                String seasonIdFromLink6 = serienStreamProvider111.getSeasonIdFromLink(strH110);
                                String strL6 = strM6.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                                if (tvShow4 != null) {
                                    poster = null;
                                } else {
                                    poster = null;
                                }
                                arrayList4.add(new Season(seasonIdFromLink6, iIntValue, strL6, poster, null, null, 48, null));
                            }
                            return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str118, str119, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList116, arrayList117, null, false, 198720, null);
                        }
                        c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                        if (c11VarB5 != null) {
                            dG = null;
                        } else {
                            dG = null;
                        }
                        if (dG == null) {
                            str5 = str4;
                            tvShow = tvShow3;
                            str7 = str3;
                            dDoubleValue = 0.0d;
                        }
                        f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                        xv1.e(f11VarA0, "select(...)");
                        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                        size = f11VarA0.size();
                        i = 0;
                        while (i < size) {
                            Object obj1110 = f11VarA0.get(i);
                            i++;
                            c11 c11Var1110 = (c11) obj1110;
                            String strD1119 = c11Var1110.d0();
                            if (tvShow != null) {
                                people = null;
                            } else {
                                people = null;
                            }
                            SerienStreamProvider serienStreamProvider112 = INSTANCE;
                            String strH111 = c11Var1110.h(str2);
                            xv1.e(strH111, "attr(...)");
                            String tvShowIdFromLink13 = serienStreamProvider112.getTvShowIdFromLink(strH111);
                            xv1.c(strD1119);
                            if (people != null) {
                                image = people.getImage();
                            } else {
                                image = null;
                            }
                            arrayList.add(new People(tvShowIdFromLink13, strD1119, image, null, null, null, null, null, 248, null));
                        }
                        if (tvShow != null) {
                            c11VarB1 = bx0Var.b0("span.description-text");
                            if (c11VarB1 != null) {
                                strD1 = c11VarB1.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 != null) {
                                str8 = strD1;
                            } else {
                                c11VarB2 = bx0Var.b0("div.series-description p");
                                if (c11VarB2 != null) {
                                    strD1 = c11VarB2.d0();
                                    str8 = strD1;
                                } else {
                                    str8 = null;
                                }
                            }
                        } else {
                            c11VarB1 = bx0Var.b0("span.description-text");
                            if (c11VarB1 != null) {
                                strD1 = c11VarB1.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 != null) {
                                str8 = strD1;
                            } else {
                                c11VarB2 = bx0Var.b0("div.series-description p");
                                if (c11VarB2 != null) {
                                    strD1 = c11VarB2.d0();
                                    str8 = strD1;
                                } else {
                                    str8 = null;
                                }
                            }
                        }
                        if (tvShow != null) {
                            c11VarB3 = bx0Var.b0("a.small.text-muted");
                            if (c11VarB3 != null) {
                                strD2 = c11VarB3.d0();
                            } else {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                str9 = "";
                            } else {
                                str9 = strD2;
                            }
                        } else {
                            c11VarB3 = bx0Var.b0("a.small.text-muted");
                            if (c11VarB3 != null) {
                                strD2 = c11VarB3.d0();
                            } else {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                str9 = "";
                            } else {
                                str9 = strD2;
                            }
                        }
                        if (tvShow != null) {
                            dDoubleValue = rating2.doubleValue();
                        }
                        if (tvShow != null) {
                            runtime = tvShow.getRuntime();
                        } else {
                            runtime = null;
                        }
                        f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                        xv1.e(f11VarA1, "select(...)");
                        arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                        size2 = f11VarA1.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj1111 = f11VarA1.get(i2);
                            i2++;
                            c11 c11Var1111 = (c11) obj1111;
                            f11 f11Var18 = f11VarA1;
                            SerienStreamProvider serienStreamProvider113 = INSTANCE;
                            TvShow tvShow12 = tvShow;
                            String strH112 = c11Var1111.h(str2);
                            xv1.e(strH112, "attr(...)");
                            String tvShowIdFromLink14 = serienStreamProvider113.getTvShowIdFromLink(strH112);
                            String strD11110 = c11Var1111.d0();
                            xv1.e(strD11110, "text(...)");
                            arrayList2.add(new People(tvShowIdFromLink14, strD11110, null, null, null, null, null, null, 252, null));
                            f11VarA1 = f11Var18;
                            tvShow = tvShow12;
                        }
                        tvShow4 = tvShow;
                        if (tvShow4 != null) {
                            f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                            size3 = f11VarA2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj1112 = f11VarA2.get(i3);
                                i3++;
                                c11 c11Var1112 = (c11) obj1112;
                                f11 f11Var19 = f11VarA2;
                                String strD11111 = c11Var1112.d0();
                                xv1.e(strD11111, "text(...)");
                                ArrayList arrayList118 = arrayList2;
                                Locale locale12 = Locale.getDefault();
                                xv1.e(locale12, "getDefault(...)");
                                String lowerCase12 = strD11111.toLowerCase(locale12);
                                xv1.e(lowerCase12, "toLowerCase(...)");
                                String strD11112 = c11Var1112.d0();
                                xv1.e(strD11112, "text(...)");
                                arrayList3.add(new Genre(lowerCase12, strD11112, null, 4, null));
                                f11VarA2 = f11Var19;
                                arrayList2 = arrayList118;
                                arrayList = arrayList;
                            }
                            list = arrayList3;
                        } else {
                            f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                            size3 = f11VarA2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj1113 = f11VarA2.get(i3);
                                i3++;
                                c11 c11Var1113 = (c11) obj1113;
                                f11 f11Var110 = f11VarA2;
                                String strD11113 = c11Var1113.d0();
                                xv1.e(strD11113, "text(...)");
                                ArrayList arrayList119 = arrayList2;
                                Locale locale13 = Locale.getDefault();
                                xv1.e(locale13, "getDefault(...)");
                                String lowerCase13 = strD11113.toLowerCase(locale13);
                                xv1.e(lowerCase13, "toLowerCase(...)");
                                String strD11114 = c11Var1113.d0();
                                xv1.e(strD11114, "text(...)");
                                arrayList3.add(new Genre(lowerCase13, strD11114, null, 4, null));
                                f11VarA2 = f11Var110;
                                arrayList2 = arrayList119;
                                arrayList = arrayList;
                            }
                            list = arrayList3;
                        }
                        ArrayList arrayList1110 = arrayList2;
                        ArrayList arrayList1111 = arrayList;
                        if (tvShow4 != null) {
                            c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                            if (c11VarB4 != null) {
                                strH2 = c11VarB4.h(str2);
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                str10 = "";
                            } else {
                                str10 = strH2;
                            }
                        } else {
                            c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                            if (c11VarB4 != null) {
                                strH2 = c11VarB4.h(str2);
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                str10 = "";
                            } else {
                                str10 = strH2;
                            }
                        }
                        if (tvShow4 != null) {
                            strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                        } else {
                            strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                        }
                        String str1110 = strNormalizeImageUrl;
                        if (tvShow4 != null) {
                            strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                        } else {
                            strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                        }
                        String str1111 = strNormalizeImageUrl2;
                        f11VarA3 = bx0Var.a0("#season-nav ul li a");
                        xv1.e(f11VarA3, "select(...)");
                        arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                        size4 = f11VarA3.size();
                        i4 = 0;
                        while (i4 < size4) {
                            Object obj1114 = f11VarA3.get(i4);
                            i4++;
                            c11 c11Var1114 = (c11) obj1114;
                            String strM7 = t00.m(c11Var1114, "text(...)");
                            numK = j24.k(strM7);
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            SerienStreamProvider serienStreamProvider114 = INSTANCE;
                            String strH113 = c11Var1114.h(str2);
                            xv1.e(strH113, "attr(...)");
                            String seasonIdFromLink7 = serienStreamProvider114.getSeasonIdFromLink(strH113);
                            String strL7 = strM7.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                            if (tvShow4 != null) {
                                poster = null;
                            } else {
                                poster = null;
                            }
                            arrayList4.add(new Season(seasonIdFromLink7, iIntValue, strL7, poster, null, null, 48, null));
                        }
                        return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str1110, str1111, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList1110, arrayList1111, null, false, 198720, null);
                        dDoubleValue = dG.doubleValue();
                        str5 = str4;
                        tvShow = tvShow3;
                        str7 = str3;
                        f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                        xv1.e(f11VarA0, "select(...)");
                        arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                        size = f11VarA0.size();
                        i = 0;
                        while (i < size) {
                            Object obj1115 = f11VarA0.get(i);
                            i++;
                            c11 c11Var1115 = (c11) obj1115;
                            String strD11115 = c11Var1115.d0();
                            if (tvShow != null) {
                                people = null;
                            } else {
                                people = null;
                            }
                            SerienStreamProvider serienStreamProvider115 = INSTANCE;
                            String strH114 = c11Var1115.h(str2);
                            xv1.e(strH114, "attr(...)");
                            String tvShowIdFromLink15 = serienStreamProvider115.getTvShowIdFromLink(strH114);
                            xv1.c(strD11115);
                            if (people != null) {
                                image = people.getImage();
                            } else {
                                image = null;
                            }
                            arrayList.add(new People(tvShowIdFromLink15, strD11115, image, null, null, null, null, null, 248, null));
                        }
                        if (tvShow != null) {
                            c11VarB1 = bx0Var.b0("span.description-text");
                            if (c11VarB1 != null) {
                                strD1 = c11VarB1.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 != null) {
                                str8 = strD1;
                            } else {
                                c11VarB2 = bx0Var.b0("div.series-description p");
                                if (c11VarB2 != null) {
                                    strD1 = c11VarB2.d0();
                                    str8 = strD1;
                                } else {
                                    str8 = null;
                                }
                            }
                        } else {
                            c11VarB1 = bx0Var.b0("span.description-text");
                            if (c11VarB1 != null) {
                                strD1 = c11VarB1.d0();
                            } else {
                                strD1 = null;
                            }
                            if (strD1 != null) {
                                str8 = strD1;
                            } else {
                                c11VarB2 = bx0Var.b0("div.series-description p");
                                if (c11VarB2 != null) {
                                    strD1 = c11VarB2.d0();
                                    str8 = strD1;
                                } else {
                                    str8 = null;
                                }
                            }
                        }
                        if (tvShow != null) {
                            c11VarB3 = bx0Var.b0("a.small.text-muted");
                            if (c11VarB3 != null) {
                                strD2 = c11VarB3.d0();
                            } else {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                str9 = "";
                            } else {
                                str9 = strD2;
                            }
                        } else {
                            c11VarB3 = bx0Var.b0("a.small.text-muted");
                            if (c11VarB3 != null) {
                                strD2 = c11VarB3.d0();
                            } else {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                str9 = "";
                            } else {
                                str9 = strD2;
                            }
                        }
                        if (tvShow != null) {
                            dDoubleValue = rating2.doubleValue();
                        }
                        if (tvShow != null) {
                            runtime = tvShow.getRuntime();
                        } else {
                            runtime = null;
                        }
                        f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                        xv1.e(f11VarA1, "select(...)");
                        arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                        size2 = f11VarA1.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj1116 = f11VarA1.get(i2);
                            i2++;
                            c11 c11Var1116 = (c11) obj1116;
                            f11 f11Var111 = f11VarA1;
                            SerienStreamProvider serienStreamProvider116 = INSTANCE;
                            TvShow tvShow13 = tvShow;
                            String strH115 = c11Var1116.h(str2);
                            xv1.e(strH115, "attr(...)");
                            String tvShowIdFromLink16 = serienStreamProvider116.getTvShowIdFromLink(strH115);
                            String strD11116 = c11Var1116.d0();
                            xv1.e(strD11116, "text(...)");
                            arrayList2.add(new People(tvShowIdFromLink16, strD11116, null, null, null, null, null, null, 252, null));
                            f11VarA1 = f11Var111;
                            tvShow = tvShow13;
                        }
                        tvShow4 = tvShow;
                        if (tvShow4 != null) {
                            f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                            size3 = f11VarA2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj1117 = f11VarA2.get(i3);
                                i3++;
                                c11 c11Var1117 = (c11) obj1117;
                                f11 f11Var112 = f11VarA2;
                                String strD11117 = c11Var1117.d0();
                                xv1.e(strD11117, "text(...)");
                                ArrayList arrayList1112 = arrayList2;
                                Locale locale14 = Locale.getDefault();
                                xv1.e(locale14, "getDefault(...)");
                                String lowerCase14 = strD11117.toLowerCase(locale14);
                                xv1.e(lowerCase14, "toLowerCase(...)");
                                String strD11118 = c11Var1117.d0();
                                xv1.e(strD11118, "text(...)");
                                arrayList3.add(new Genre(lowerCase14, strD11118, null, 4, null));
                                f11VarA2 = f11Var112;
                                arrayList2 = arrayList1112;
                                arrayList = arrayList;
                            }
                            list = arrayList3;
                        } else {
                            f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                            xv1.e(f11VarA2, "select(...)");
                            arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                            size3 = f11VarA2.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj1118 = f11VarA2.get(i3);
                                i3++;
                                c11 c11Var1118 = (c11) obj1118;
                                f11 f11Var113 = f11VarA2;
                                String strD11119 = c11Var1118.d0();
                                xv1.e(strD11119, "text(...)");
                                ArrayList arrayList1113 = arrayList2;
                                Locale locale15 = Locale.getDefault();
                                xv1.e(locale15, "getDefault(...)");
                                String lowerCase15 = strD11119.toLowerCase(locale15);
                                xv1.e(lowerCase15, "toLowerCase(...)");
                                String strD111110 = c11Var1118.d0();
                                xv1.e(strD111110, "text(...)");
                                arrayList3.add(new Genre(lowerCase15, strD111110, null, 4, null));
                                f11VarA2 = f11Var113;
                                arrayList2 = arrayList1113;
                                arrayList = arrayList;
                            }
                            list = arrayList3;
                        }
                        ArrayList arrayList1114 = arrayList2;
                        ArrayList arrayList1115 = arrayList;
                        if (tvShow4 != null) {
                            c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                            if (c11VarB4 != null) {
                                strH2 = c11VarB4.h(str2);
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                str10 = "";
                            } else {
                                str10 = strH2;
                            }
                        } else {
                            c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                            if (c11VarB4 != null) {
                                strH2 = c11VarB4.h(str2);
                            } else {
                                strH2 = null;
                            }
                            if (strH2 == null) {
                                str10 = "";
                            } else {
                                str10 = strH2;
                            }
                        }
                        if (tvShow4 != null) {
                            strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                        } else {
                            strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                        }
                        String str1112 = strNormalizeImageUrl;
                        if (tvShow4 != null) {
                            strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                        } else {
                            strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                        }
                        String str1113 = strNormalizeImageUrl2;
                        f11VarA3 = bx0Var.a0("#season-nav ul li a");
                        xv1.e(f11VarA3, "select(...)");
                        arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                        size4 = f11VarA3.size();
                        i4 = 0;
                        while (i4 < size4) {
                            Object obj1119 = f11VarA3.get(i4);
                            i4++;
                            c11 c11Var1119 = (c11) obj1119;
                            String strM8 = t00.m(c11Var1119, "text(...)");
                            numK = j24.k(strM8);
                            if (numK != null) {
                                iIntValue = numK.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            SerienStreamProvider serienStreamProvider117 = INSTANCE;
                            String strH116 = c11Var1119.h(str2);
                            xv1.e(strH116, "attr(...)");
                            String seasonIdFromLink8 = serienStreamProvider117.getSeasonIdFromLink(strH116);
                            String strL8 = strM8.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                            if (tvShow4 != null) {
                                poster = null;
                            } else {
                                poster = null;
                            }
                            arrayList4.add(new Season(seasonIdFromLink8, iIntValue, strL8, poster, null, null, 48, null));
                        }
                        return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str1112, str1113, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList1114, arrayList1115, null, false, 198720, null);
                    }
                }
                tvShow3 = tvShow;
                bx0Var2 = null;
                if (bx0Var2 != null) {
                    c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                    if (c11VarB5 != null) {
                        dG = null;
                    } else {
                        dG = null;
                    }
                    if (dG == null) {
                        str5 = str4;
                        tvShow = tvShow3;
                    }
                    f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                    size = f11VarA0.size();
                    i = 0;
                    while (i < size) {
                        Object obj11110 = f11VarA0.get(i);
                        i++;
                        c11 c11Var11110 = (c11) obj11110;
                        String strD111111 = c11Var11110.d0();
                        if (tvShow != null) {
                            people = null;
                        } else {
                            people = null;
                        }
                        SerienStreamProvider serienStreamProvider118 = INSTANCE;
                        String strH117 = c11Var11110.h(str2);
                        xv1.e(strH117, "attr(...)");
                        String tvShowIdFromLink17 = serienStreamProvider118.getTvShowIdFromLink(strH117);
                        xv1.c(strD111111);
                        if (people != null) {
                            image = people.getImage();
                        } else {
                            image = null;
                        }
                        arrayList.add(new People(tvShowIdFromLink17, strD111111, image, null, null, null, null, null, 248, null));
                    }
                    if (tvShow != null) {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    } else {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    }
                    if (tvShow != null) {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    } else {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    }
                    if (tvShow != null) {
                        dDoubleValue = rating2.doubleValue();
                    }
                    if (tvShow != null) {
                        runtime = tvShow.getRuntime();
                    } else {
                        runtime = null;
                    }
                    f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                    xv1.e(f11VarA1, "select(...)");
                    arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                    size2 = f11VarA1.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj11111 = f11VarA1.get(i2);
                        i2++;
                        c11 c11Var11111 = (c11) obj11111;
                        f11 f11Var114 = f11VarA1;
                        SerienStreamProvider serienStreamProvider119 = INSTANCE;
                        TvShow tvShow14 = tvShow;
                        String strH118 = c11Var11111.h(str2);
                        xv1.e(strH118, "attr(...)");
                        String tvShowIdFromLink18 = serienStreamProvider119.getTvShowIdFromLink(strH118);
                        String strD111112 = c11Var11111.d0();
                        xv1.e(strD111112, "text(...)");
                        arrayList2.add(new People(tvShowIdFromLink18, strD111112, null, null, null, null, null, null, 252, null));
                        f11VarA1 = f11Var114;
                        tvShow = tvShow14;
                    }
                    tvShow4 = tvShow;
                    if (tvShow4 != null) {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj11112 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var11112 = (c11) obj11112;
                            f11 f11Var115 = f11VarA2;
                            String strD111113 = c11Var11112.d0();
                            xv1.e(strD111113, "text(...)");
                            ArrayList arrayList1116 = arrayList2;
                            Locale locale16 = Locale.getDefault();
                            xv1.e(locale16, "getDefault(...)");
                            String lowerCase16 = strD111113.toLowerCase(locale16);
                            xv1.e(lowerCase16, "toLowerCase(...)");
                            String strD111114 = c11Var11112.d0();
                            xv1.e(strD111114, "text(...)");
                            arrayList3.add(new Genre(lowerCase16, strD111114, null, 4, null));
                            f11VarA2 = f11Var115;
                            arrayList2 = arrayList1116;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    } else {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj11113 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var11113 = (c11) obj11113;
                            f11 f11Var116 = f11VarA2;
                            String strD111115 = c11Var11113.d0();
                            xv1.e(strD111115, "text(...)");
                            ArrayList arrayList1117 = arrayList2;
                            Locale locale17 = Locale.getDefault();
                            xv1.e(locale17, "getDefault(...)");
                            String lowerCase17 = strD111115.toLowerCase(locale17);
                            xv1.e(lowerCase17, "toLowerCase(...)");
                            String strD111116 = c11Var11113.d0();
                            xv1.e(strD111116, "text(...)");
                            arrayList3.add(new Genre(lowerCase17, strD111116, null, 4, null));
                            f11VarA2 = f11Var116;
                            arrayList2 = arrayList1117;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    }
                    ArrayList arrayList1118 = arrayList2;
                    ArrayList arrayList1119 = arrayList;
                    if (tvShow4 != null) {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    } else {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    }
                    if (tvShow4 != null) {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    } else {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    }
                    String str1114 = strNormalizeImageUrl;
                    if (tvShow4 != null) {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    } else {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    }
                    String str1115 = strNormalizeImageUrl2;
                    f11VarA3 = bx0Var.a0("#season-nav ul li a");
                    xv1.e(f11VarA3, "select(...)");
                    arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                    size4 = f11VarA3.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj11114 = f11VarA3.get(i4);
                        i4++;
                        c11 c11Var11114 = (c11) obj11114;
                        String strM9 = t00.m(c11Var11114, "text(...)");
                        numK = j24.k(strM9);
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        SerienStreamProvider serienStreamProvider1110 = INSTANCE;
                        String strH119 = c11Var11114.h(str2);
                        xv1.e(strH119, "attr(...)");
                        String seasonIdFromLink9 = serienStreamProvider1110.getSeasonIdFromLink(strH119);
                        String strL9 = strM9.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                        if (tvShow4 != null) {
                            poster = null;
                        } else {
                            poster = null;
                        }
                        arrayList4.add(new Season(seasonIdFromLink9, iIntValue, strL9, poster, null, null, 48, null));
                    }
                    return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str1114, str1115, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList1118, arrayList1119, null, false, 198720, null);
                }
                c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                if (c11VarB5 != null) {
                    dG = null;
                } else {
                    dG = null;
                }
                if (dG == null) {
                    str5 = str4;
                    tvShow = tvShow3;
                }
                f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i = 0;
                while (i < size) {
                    Object obj11115 = f11VarA0.get(i);
                    i++;
                    c11 c11Var11115 = (c11) obj11115;
                    String strD111117 = c11Var11115.d0();
                    if (tvShow != null) {
                        people = null;
                    } else {
                        people = null;
                    }
                    SerienStreamProvider serienStreamProvider1111 = INSTANCE;
                    String strH1110 = c11Var11115.h(str2);
                    xv1.e(strH1110, "attr(...)");
                    String tvShowIdFromLink19 = serienStreamProvider1111.getTvShowIdFromLink(strH1110);
                    xv1.c(strD111117);
                    if (people != null) {
                        image = people.getImage();
                    } else {
                        image = null;
                    }
                    arrayList.add(new People(tvShowIdFromLink19, strD111117, image, null, null, null, null, null, 248, null));
                }
                if (tvShow != null) {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                } else {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                }
                if (tvShow != null) {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                } else {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                }
                if (tvShow != null) {
                    dDoubleValue = rating2.doubleValue();
                }
                if (tvShow != null) {
                    runtime = tvShow.getRuntime();
                } else {
                    runtime = null;
                }
                f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                xv1.e(f11VarA1, "select(...)");
                arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                size2 = f11VarA1.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj11116 = f11VarA1.get(i2);
                    i2++;
                    c11 c11Var11116 = (c11) obj11116;
                    f11 f11Var117 = f11VarA1;
                    SerienStreamProvider serienStreamProvider1112 = INSTANCE;
                    TvShow tvShow15 = tvShow;
                    String strH1111 = c11Var11116.h(str2);
                    xv1.e(strH1111, "attr(...)");
                    String tvShowIdFromLink110 = serienStreamProvider1112.getTvShowIdFromLink(strH1111);
                    String strD111118 = c11Var11116.d0();
                    xv1.e(strD111118, "text(...)");
                    arrayList2.add(new People(tvShowIdFromLink110, strD111118, null, null, null, null, null, null, 252, null));
                    f11VarA1 = f11Var117;
                    tvShow = tvShow15;
                }
                tvShow4 = tvShow;
                if (tvShow4 != null) {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj11117 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var11117 = (c11) obj11117;
                        f11 f11Var118 = f11VarA2;
                        String strD111119 = c11Var11117.d0();
                        xv1.e(strD111119, "text(...)");
                        ArrayList arrayList11110 = arrayList2;
                        Locale locale18 = Locale.getDefault();
                        xv1.e(locale18, "getDefault(...)");
                        String lowerCase18 = strD111119.toLowerCase(locale18);
                        xv1.e(lowerCase18, "toLowerCase(...)");
                        String strD1111110 = c11Var11117.d0();
                        xv1.e(strD1111110, "text(...)");
                        arrayList3.add(new Genre(lowerCase18, strD1111110, null, 4, null));
                        f11VarA2 = f11Var118;
                        arrayList2 = arrayList11110;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                } else {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj11118 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var11118 = (c11) obj11118;
                        f11 f11Var119 = f11VarA2;
                        String strD1111111 = c11Var11118.d0();
                        xv1.e(strD1111111, "text(...)");
                        ArrayList arrayList11111 = arrayList2;
                        Locale locale19 = Locale.getDefault();
                        xv1.e(locale19, "getDefault(...)");
                        String lowerCase19 = strD1111111.toLowerCase(locale19);
                        xv1.e(lowerCase19, "toLowerCase(...)");
                        String strD1111112 = c11Var11118.d0();
                        xv1.e(strD1111112, "text(...)");
                        arrayList3.add(new Genre(lowerCase19, strD1111112, null, 4, null));
                        f11VarA2 = f11Var119;
                        arrayList2 = arrayList11111;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                }
                ArrayList arrayList11112 = arrayList2;
                ArrayList arrayList11113 = arrayList;
                if (tvShow4 != null) {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                } else {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                }
                if (tvShow4 != null) {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                } else {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                }
                String str1116 = strNormalizeImageUrl;
                if (tvShow4 != null) {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                } else {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                }
                String str1117 = strNormalizeImageUrl2;
                f11VarA3 = bx0Var.a0("#season-nav ul li a");
                xv1.e(f11VarA3, "select(...)");
                arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                size4 = f11VarA3.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj11119 = f11VarA3.get(i4);
                    i4++;
                    c11 c11Var11119 = (c11) obj11119;
                    String strM10 = t00.m(c11Var11119, "text(...)");
                    numK = j24.k(strM10);
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    SerienStreamProvider serienStreamProvider1113 = INSTANCE;
                    String strH1112 = c11Var11119.h(str2);
                    xv1.e(strH1112, "attr(...)");
                    String seasonIdFromLink10 = serienStreamProvider1113.getSeasonIdFromLink(strH1112);
                    String strL10 = strM10.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                    if (tvShow4 != null) {
                        poster = null;
                    } else {
                        poster = null;
                    }
                    arrayList4.add(new Season(seasonIdFromLink10, iIntValue, strL10, poster, null, null, 48, null));
                }
                return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str1116, str1117, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList11112, arrayList11113, null, false, 198720, null);
                dDoubleValue = dG.doubleValue();
                str5 = str4;
                tvShow = tvShow3;
                str7 = str3;
                f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i = 0;
                while (i < size) {
                    Object obj111110 = f11VarA0.get(i);
                    i++;
                    c11 c11Var111110 = (c11) obj111110;
                    String strD1111113 = c11Var111110.d0();
                    if (tvShow != null) {
                        people = null;
                    } else {
                        people = null;
                    }
                    SerienStreamProvider serienStreamProvider1114 = INSTANCE;
                    String strH1113 = c11Var111110.h(str2);
                    xv1.e(strH1113, "attr(...)");
                    String tvShowIdFromLink111 = serienStreamProvider1114.getTvShowIdFromLink(strH1113);
                    xv1.c(strD1111113);
                    if (people != null) {
                        image = people.getImage();
                    } else {
                        image = null;
                    }
                    arrayList.add(new People(tvShowIdFromLink111, strD1111113, image, null, null, null, null, null, 248, null));
                }
                if (tvShow != null) {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                } else {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                }
                if (tvShow != null) {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                } else {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                }
                if (tvShow != null) {
                    dDoubleValue = rating2.doubleValue();
                }
                if (tvShow != null) {
                    runtime = tvShow.getRuntime();
                } else {
                    runtime = null;
                }
                f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                xv1.e(f11VarA1, "select(...)");
                arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                size2 = f11VarA1.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj111111 = f11VarA1.get(i2);
                    i2++;
                    c11 c11Var111111 = (c11) obj111111;
                    f11 f11Var1110 = f11VarA1;
                    SerienStreamProvider serienStreamProvider1115 = INSTANCE;
                    TvShow tvShow16 = tvShow;
                    String strH1114 = c11Var111111.h(str2);
                    xv1.e(strH1114, "attr(...)");
                    String tvShowIdFromLink112 = serienStreamProvider1115.getTvShowIdFromLink(strH1114);
                    String strD1111114 = c11Var111111.d0();
                    xv1.e(strD1111114, "text(...)");
                    arrayList2.add(new People(tvShowIdFromLink112, strD1111114, null, null, null, null, null, null, 252, null));
                    f11VarA1 = f11Var1110;
                    tvShow = tvShow16;
                }
                tvShow4 = tvShow;
                if (tvShow4 != null) {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj111112 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var111112 = (c11) obj111112;
                        f11 f11Var1111 = f11VarA2;
                        String strD1111115 = c11Var111112.d0();
                        xv1.e(strD1111115, "text(...)");
                        ArrayList arrayList11114 = arrayList2;
                        Locale locale110 = Locale.getDefault();
                        xv1.e(locale110, "getDefault(...)");
                        String lowerCase110 = strD1111115.toLowerCase(locale110);
                        xv1.e(lowerCase110, "toLowerCase(...)");
                        String strD1111116 = c11Var111112.d0();
                        xv1.e(strD1111116, "text(...)");
                        arrayList3.add(new Genre(lowerCase110, strD1111116, null, 4, null));
                        f11VarA2 = f11Var1111;
                        arrayList2 = arrayList11114;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                } else {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj111113 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var111113 = (c11) obj111113;
                        f11 f11Var1112 = f11VarA2;
                        String strD1111117 = c11Var111113.d0();
                        xv1.e(strD1111117, "text(...)");
                        ArrayList arrayList11115 = arrayList2;
                        Locale locale111 = Locale.getDefault();
                        xv1.e(locale111, "getDefault(...)");
                        String lowerCase111 = strD1111117.toLowerCase(locale111);
                        xv1.e(lowerCase111, "toLowerCase(...)");
                        String strD1111118 = c11Var111113.d0();
                        xv1.e(strD1111118, "text(...)");
                        arrayList3.add(new Genre(lowerCase111, strD1111118, null, 4, null));
                        f11VarA2 = f11Var1112;
                        arrayList2 = arrayList11115;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                }
                ArrayList arrayList11116 = arrayList2;
                ArrayList arrayList11117 = arrayList;
                if (tvShow4 != null) {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                } else {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                }
                if (tvShow4 != null) {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                } else {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                }
                String str1118 = strNormalizeImageUrl;
                if (tvShow4 != null) {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                } else {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                }
                String str1119 = strNormalizeImageUrl2;
                f11VarA3 = bx0Var.a0("#season-nav ul li a");
                xv1.e(f11VarA3, "select(...)");
                arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                size4 = f11VarA3.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj111114 = f11VarA3.get(i4);
                    i4++;
                    c11 c11Var111114 = (c11) obj111114;
                    String strM11 = t00.m(c11Var111114, "text(...)");
                    numK = j24.k(strM11);
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    SerienStreamProvider serienStreamProvider1116 = INSTANCE;
                    String strH1115 = c11Var111114.h(str2);
                    xv1.e(strH1115, "attr(...)");
                    String seasonIdFromLink11 = serienStreamProvider1116.getSeasonIdFromLink(strH1115);
                    String strL11 = strM11.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                    if (tvShow4 != null) {
                        poster = null;
                    } else {
                        poster = null;
                    }
                    arrayList4.add(new Season(seasonIdFromLink11, iIntValue, strL11, poster, null, null, 48, null));
                }
                return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str1118, str1119, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList11116, arrayList11117, null, false, 198720, null);
            }
            str5 = str4;
            str7 = str3;
            dDoubleValue = 0.0d;
            f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj111115 = f11VarA0.get(i);
                i++;
                c11 c11Var111115 = (c11) obj111115;
                String strD1111119 = c11Var111115.d0();
                if (tvShow != null) {
                    people = null;
                } else {
                    people = null;
                }
                SerienStreamProvider serienStreamProvider1117 = INSTANCE;
                String strH1116 = c11Var111115.h(str2);
                xv1.e(strH1116, "attr(...)");
                String tvShowIdFromLink113 = serienStreamProvider1117.getTvShowIdFromLink(strH1116);
                xv1.c(strD1111119);
                if (people != null) {
                    image = people.getImage();
                } else {
                    image = null;
                }
                arrayList.add(new People(tvShowIdFromLink113, strD1111119, image, null, null, null, null, null, 248, null));
            }
            if (tvShow != null) {
                c11VarB1 = bx0Var.b0("span.description-text");
                if (c11VarB1 != null) {
                    strD1 = c11VarB1.d0();
                } else {
                    strD1 = null;
                }
                if (strD1 != null) {
                    str8 = strD1;
                } else {
                    c11VarB2 = bx0Var.b0("div.series-description p");
                    if (c11VarB2 != null) {
                        strD1 = c11VarB2.d0();
                        str8 = strD1;
                    } else {
                        str8 = null;
                    }
                }
            } else {
                c11VarB1 = bx0Var.b0("span.description-text");
                if (c11VarB1 != null) {
                    strD1 = c11VarB1.d0();
                } else {
                    strD1 = null;
                }
                if (strD1 != null) {
                    str8 = strD1;
                } else {
                    c11VarB2 = bx0Var.b0("div.series-description p");
                    if (c11VarB2 != null) {
                        strD1 = c11VarB2.d0();
                        str8 = strD1;
                    } else {
                        str8 = null;
                    }
                }
            }
            if (tvShow != null) {
                c11VarB3 = bx0Var.b0("a.small.text-muted");
                if (c11VarB3 != null) {
                    strD2 = c11VarB3.d0();
                } else {
                    strD2 = null;
                }
                if (strD2 == null) {
                    str9 = "";
                } else {
                    str9 = strD2;
                }
            } else {
                c11VarB3 = bx0Var.b0("a.small.text-muted");
                if (c11VarB3 != null) {
                    strD2 = c11VarB3.d0();
                } else {
                    strD2 = null;
                }
                if (strD2 == null) {
                    str9 = "";
                } else {
                    str9 = strD2;
                }
            }
            if (tvShow != null) {
                dDoubleValue = rating2.doubleValue();
            }
            if (tvShow != null) {
                runtime = tvShow.getRuntime();
            } else {
                runtime = null;
            }
            f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
            xv1.e(f11VarA1, "select(...)");
            arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
            size2 = f11VarA1.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj111116 = f11VarA1.get(i2);
                i2++;
                c11 c11Var111116 = (c11) obj111116;
                f11 f11Var1113 = f11VarA1;
                SerienStreamProvider serienStreamProvider1118 = INSTANCE;
                TvShow tvShow17 = tvShow;
                String strH1117 = c11Var111116.h(str2);
                xv1.e(strH1117, "attr(...)");
                String tvShowIdFromLink114 = serienStreamProvider1118.getTvShowIdFromLink(strH1117);
                String strD11111110 = c11Var111116.d0();
                xv1.e(strD11111110, "text(...)");
                arrayList2.add(new People(tvShowIdFromLink114, strD11111110, null, null, null, null, null, null, 252, null));
                f11VarA1 = f11Var1113;
                tvShow = tvShow17;
            }
            tvShow4 = tvShow;
            if (tvShow4 != null) {
                f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                xv1.e(f11VarA2, "select(...)");
                arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                size3 = f11VarA2.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj111117 = f11VarA2.get(i3);
                    i3++;
                    c11 c11Var111117 = (c11) obj111117;
                    f11 f11Var1114 = f11VarA2;
                    String strD11111111 = c11Var111117.d0();
                    xv1.e(strD11111111, "text(...)");
                    ArrayList arrayList11118 = arrayList2;
                    Locale locale112 = Locale.getDefault();
                    xv1.e(locale112, "getDefault(...)");
                    String lowerCase112 = strD11111111.toLowerCase(locale112);
                    xv1.e(lowerCase112, "toLowerCase(...)");
                    String strD11111112 = c11Var111117.d0();
                    xv1.e(strD11111112, "text(...)");
                    arrayList3.add(new Genre(lowerCase112, strD11111112, null, 4, null));
                    f11VarA2 = f11Var1114;
                    arrayList2 = arrayList11118;
                    arrayList = arrayList;
                }
                list = arrayList3;
            } else {
                f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                xv1.e(f11VarA2, "select(...)");
                arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                size3 = f11VarA2.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj111118 = f11VarA2.get(i3);
                    i3++;
                    c11 c11Var111118 = (c11) obj111118;
                    f11 f11Var1115 = f11VarA2;
                    String strD11111113 = c11Var111118.d0();
                    xv1.e(strD11111113, "text(...)");
                    ArrayList arrayList11119 = arrayList2;
                    Locale locale113 = Locale.getDefault();
                    xv1.e(locale113, "getDefault(...)");
                    String lowerCase113 = strD11111113.toLowerCase(locale113);
                    xv1.e(lowerCase113, "toLowerCase(...)");
                    String strD11111114 = c11Var111118.d0();
                    xv1.e(strD11111114, "text(...)");
                    arrayList3.add(new Genre(lowerCase113, strD11111114, null, 4, null));
                    f11VarA2 = f11Var1115;
                    arrayList2 = arrayList11119;
                    arrayList = arrayList;
                }
                list = arrayList3;
            }
            ArrayList arrayList111110 = arrayList2;
            ArrayList arrayList111111 = arrayList;
            if (tvShow4 != null) {
                c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                if (c11VarB4 != null) {
                    strH2 = c11VarB4.h(str2);
                } else {
                    strH2 = null;
                }
                if (strH2 == null) {
                    str10 = "";
                } else {
                    str10 = strH2;
                }
            } else {
                c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                if (c11VarB4 != null) {
                    strH2 = c11VarB4.h(str2);
                } else {
                    strH2 = null;
                }
                if (strH2 == null) {
                    str10 = "";
                } else {
                    str10 = strH2;
                }
            }
            if (tvShow4 != null) {
                strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
            } else {
                strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
            }
            String str11110 = strNormalizeImageUrl;
            if (tvShow4 != null) {
                strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
            } else {
                strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
            }
            String str11111 = strNormalizeImageUrl2;
            f11VarA3 = bx0Var.a0("#season-nav ul li a");
            xv1.e(f11VarA3, "select(...)");
            arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
            size4 = f11VarA3.size();
            i4 = 0;
            while (i4 < size4) {
                Object obj111119 = f11VarA3.get(i4);
                i4++;
                c11 c11Var111119 = (c11) obj111119;
                String strM12 = t00.m(c11Var111119, "text(...)");
                numK = j24.k(strM12);
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                SerienStreamProvider serienStreamProvider1119 = INSTANCE;
                String strH1118 = c11Var111119.h(str2);
                xv1.e(strH1118, "attr(...)");
                String seasonIdFromLink12 = serienStreamProvider1119.getSeasonIdFromLink(strH1118);
                String strL12 = strM12.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                if (tvShow4 != null) {
                    poster = null;
                } else {
                    poster = null;
                }
                arrayList4.add(new Season(seasonIdFromLink12, iIntValue, strL12, poster, null, null, 48, null));
            }
            return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str11110, str11111, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList111110, arrayList111111, null, false, 198720, null);
        }
        str12 = (String) c03922.L$1;
        serienStreamProvider = (SerienStreamProvider) c03922.L$0;
        o56.d(tvShow5);
        bx0 bx0Var3 = (bx0) tvShow5;
        c11 c11VarB7 = bx0Var3.b0("h1");
        if (c11VarB7 == null || (strD0 = c11VarB7.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
            string = "";
        }
        TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
        String language2 = serienStreamProvider.getLanguage();
        c03922.L$0 = serienStreamProvider;
        c03922.L$1 = str12;
        c03922.L$2 = bx0Var3;
        c03922.L$3 = string;
        c03922.label = 2;
        String str20 = string;
        SerienStreamProvider serienStreamProvider20 = serienStreamProvider;
        str2 = "href";
        Object tvShow$default = TmdbUtils.getTvShow$default(tmdbUtils, str20, null, language2, c03922, 2, null);
        if (tvShow$default != tk0Var) {
            str3 = str12;
            str4 = str20;
            bx0Var = bx0Var3;
            tvShow5 = tvShow$default;
            serienStreamProvider2 = serienStreamProvider20;
            tvShow = (TvShow) tvShow5;
            if (tvShow != null) {
                rating = tvShow.getRating();
            } else {
                rating = null;
            }
            if (rating == null) {
                c11VarB0 = bx0Var.b0("a[href*='imdb.com']");
                if (c11VarB0 != null) {
                    strH = c11VarB0.h(str2);
                } else {
                    strH = null;
                }
                if (strH == null) {
                    strH = "";
                }
                if (strH.length() > 0) {
                    SerienStreamService service4 = serienStreamProvider2.getService();
                    c03922.L$0 = serienStreamProvider2;
                    c03922.L$1 = str3;
                    c03922.L$2 = bx0Var;
                    c03922.L$3 = str4;
                    c03922.L$4 = tvShow;
                    c03922.label = 3;
                    customUrl = service4.getCustomUrl(strH, c03922);
                    if (customUrl != tk0Var) {
                        str6 = str4;
                        tvShow2 = tvShow;
                        tvShow5 = customUrl;
                        serienStreamProvider3 = serienStreamProvider2;
                        bx0Var2 = (bx0) tvShow5;
                        String str1120 = str6;
                        tvShow3 = tvShow2;
                        str4 = str1120;
                        serienStreamProvider2 = serienStreamProvider3;
                    }
                } else {
                    tvShow3 = tvShow;
                    bx0Var2 = null;
                }
                if (bx0Var2 != null) {
                    c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                    if (c11VarB5 != null) {
                        dG = null;
                    } else {
                        dG = null;
                    }
                    if (dG == null) {
                        str5 = str4;
                        tvShow = tvShow3;
                    }
                    f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                    xv1.e(f11VarA0, "select(...)");
                    arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                    size = f11VarA0.size();
                    i = 0;
                    while (i < size) {
                        Object obj1111110 = f11VarA0.get(i);
                        i++;
                        c11 c11Var1111110 = (c11) obj1111110;
                        String strD11111115 = c11Var1111110.d0();
                        if (tvShow != null) {
                            people = null;
                        } else {
                            people = null;
                        }
                        SerienStreamProvider serienStreamProvider11110 = INSTANCE;
                        String strH1119 = c11Var1111110.h(str2);
                        xv1.e(strH1119, "attr(...)");
                        String tvShowIdFromLink115 = serienStreamProvider11110.getTvShowIdFromLink(strH1119);
                        xv1.c(strD11111115);
                        if (people != null) {
                            image = people.getImage();
                        } else {
                            image = null;
                        }
                        arrayList.add(new People(tvShowIdFromLink115, strD11111115, image, null, null, null, null, null, 248, null));
                    }
                    if (tvShow != null) {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    } else {
                        c11VarB1 = bx0Var.b0("span.description-text");
                        if (c11VarB1 != null) {
                            strD1 = c11VarB1.d0();
                        } else {
                            strD1 = null;
                        }
                        if (strD1 != null) {
                            str8 = strD1;
                        } else {
                            c11VarB2 = bx0Var.b0("div.series-description p");
                            if (c11VarB2 != null) {
                                strD1 = c11VarB2.d0();
                                str8 = strD1;
                            } else {
                                str8 = null;
                            }
                        }
                    }
                    if (tvShow != null) {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    } else {
                        c11VarB3 = bx0Var.b0("a.small.text-muted");
                        if (c11VarB3 != null) {
                            strD2 = c11VarB3.d0();
                        } else {
                            strD2 = null;
                        }
                        if (strD2 == null) {
                            str9 = "";
                        } else {
                            str9 = strD2;
                        }
                    }
                    if (tvShow != null) {
                        dDoubleValue = rating2.doubleValue();
                    }
                    if (tvShow != null) {
                        runtime = tvShow.getRuntime();
                    } else {
                        runtime = null;
                    }
                    f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                    xv1.e(f11VarA1, "select(...)");
                    arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                    size2 = f11VarA1.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj1111111 = f11VarA1.get(i2);
                        i2++;
                        c11 c11Var1111111 = (c11) obj1111111;
                        f11 f11Var1116 = f11VarA1;
                        SerienStreamProvider serienStreamProvider11111 = INSTANCE;
                        TvShow tvShow18 = tvShow;
                        String strH11110 = c11Var1111111.h(str2);
                        xv1.e(strH11110, "attr(...)");
                        String tvShowIdFromLink116 = serienStreamProvider11111.getTvShowIdFromLink(strH11110);
                        String strD11111116 = c11Var1111111.d0();
                        xv1.e(strD11111116, "text(...)");
                        arrayList2.add(new People(tvShowIdFromLink116, strD11111116, null, null, null, null, null, null, 252, null));
                        f11VarA1 = f11Var1116;
                        tvShow = tvShow18;
                    }
                    tvShow4 = tvShow;
                    if (tvShow4 != null) {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj1111112 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var1111112 = (c11) obj1111112;
                            f11 f11Var1117 = f11VarA2;
                            String strD11111117 = c11Var1111112.d0();
                            xv1.e(strD11111117, "text(...)");
                            ArrayList arrayList111112 = arrayList2;
                            Locale locale114 = Locale.getDefault();
                            xv1.e(locale114, "getDefault(...)");
                            String lowerCase114 = strD11111117.toLowerCase(locale114);
                            xv1.e(lowerCase114, "toLowerCase(...)");
                            String strD11111118 = c11Var1111112.d0();
                            xv1.e(strD11111118, "text(...)");
                            arrayList3.add(new Genre(lowerCase114, strD11111118, null, 4, null));
                            f11VarA2 = f11Var1117;
                            arrayList2 = arrayList111112;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    } else {
                        f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                        xv1.e(f11VarA2, "select(...)");
                        arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                        size3 = f11VarA2.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj1111113 = f11VarA2.get(i3);
                            i3++;
                            c11 c11Var1111113 = (c11) obj1111113;
                            f11 f11Var1118 = f11VarA2;
                            String strD11111119 = c11Var1111113.d0();
                            xv1.e(strD11111119, "text(...)");
                            ArrayList arrayList111113 = arrayList2;
                            Locale locale115 = Locale.getDefault();
                            xv1.e(locale115, "getDefault(...)");
                            String lowerCase115 = strD11111119.toLowerCase(locale115);
                            xv1.e(lowerCase115, "toLowerCase(...)");
                            String strD111111110 = c11Var1111113.d0();
                            xv1.e(strD111111110, "text(...)");
                            arrayList3.add(new Genre(lowerCase115, strD111111110, null, 4, null));
                            f11VarA2 = f11Var1118;
                            arrayList2 = arrayList111113;
                            arrayList = arrayList;
                        }
                        list = arrayList3;
                    }
                    ArrayList arrayList111114 = arrayList2;
                    ArrayList arrayList111115 = arrayList;
                    if (tvShow4 != null) {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    } else {
                        c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                        if (c11VarB4 != null) {
                            strH2 = c11VarB4.h(str2);
                        } else {
                            strH2 = null;
                        }
                        if (strH2 == null) {
                            str10 = "";
                        } else {
                            str10 = strH2;
                        }
                    }
                    if (tvShow4 != null) {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    } else {
                        strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                    }
                    String str11112 = strNormalizeImageUrl;
                    if (tvShow4 != null) {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    } else {
                        strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                    }
                    String str11113 = strNormalizeImageUrl2;
                    f11VarA3 = bx0Var.a0("#season-nav ul li a");
                    xv1.e(f11VarA3, "select(...)");
                    arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                    size4 = f11VarA3.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj1111114 = f11VarA3.get(i4);
                        i4++;
                        c11 c11Var1111114 = (c11) obj1111114;
                        String strM13 = t00.m(c11Var1111114, "text(...)");
                        numK = j24.k(strM13);
                        if (numK != null) {
                            iIntValue = numK.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        SerienStreamProvider serienStreamProvider11112 = INSTANCE;
                        String strH11111 = c11Var1111114.h(str2);
                        xv1.e(strH11111, "attr(...)");
                        String seasonIdFromLink13 = serienStreamProvider11112.getSeasonIdFromLink(strH11111);
                        String strL13 = strM13.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                        if (tvShow4 != null) {
                            poster = null;
                        } else {
                            poster = null;
                        }
                        arrayList4.add(new Season(seasonIdFromLink13, iIntValue, strL13, poster, null, null, 48, null));
                    }
                    return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str11112, str11113, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList111114, arrayList111115, null, false, 198720, null);
                }
                c11VarB5 = bx0Var.b0(".text-white-50:contains(Bewertungen)");
                if (c11VarB5 != null) {
                    dG = null;
                } else {
                    dG = null;
                }
                if (dG == null) {
                    str5 = str4;
                    tvShow = tvShow3;
                }
                f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i = 0;
                while (i < size) {
                    Object obj1111115 = f11VarA0.get(i);
                    i++;
                    c11 c11Var1111115 = (c11) obj1111115;
                    String strD111111111 = c11Var1111115.d0();
                    if (tvShow != null) {
                        people = null;
                    } else {
                        people = null;
                    }
                    SerienStreamProvider serienStreamProvider11113 = INSTANCE;
                    String strH11112 = c11Var1111115.h(str2);
                    xv1.e(strH11112, "attr(...)");
                    String tvShowIdFromLink117 = serienStreamProvider11113.getTvShowIdFromLink(strH11112);
                    xv1.c(strD111111111);
                    if (people != null) {
                        image = people.getImage();
                    } else {
                        image = null;
                    }
                    arrayList.add(new People(tvShowIdFromLink117, strD111111111, image, null, null, null, null, null, 248, null));
                }
                if (tvShow != null) {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                } else {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                }
                if (tvShow != null) {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                } else {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                }
                if (tvShow != null) {
                    dDoubleValue = rating2.doubleValue();
                }
                if (tvShow != null) {
                    runtime = tvShow.getRuntime();
                } else {
                    runtime = null;
                }
                f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                xv1.e(f11VarA1, "select(...)");
                arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                size2 = f11VarA1.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj1111116 = f11VarA1.get(i2);
                    i2++;
                    c11 c11Var1111116 = (c11) obj1111116;
                    f11 f11Var1119 = f11VarA1;
                    SerienStreamProvider serienStreamProvider11114 = INSTANCE;
                    TvShow tvShow19 = tvShow;
                    String strH11113 = c11Var1111116.h(str2);
                    xv1.e(strH11113, "attr(...)");
                    String tvShowIdFromLink118 = serienStreamProvider11114.getTvShowIdFromLink(strH11113);
                    String strD111111112 = c11Var1111116.d0();
                    xv1.e(strD111111112, "text(...)");
                    arrayList2.add(new People(tvShowIdFromLink118, strD111111112, null, null, null, null, null, null, 252, null));
                    f11VarA1 = f11Var1119;
                    tvShow = tvShow19;
                }
                tvShow4 = tvShow;
                if (tvShow4 != null) {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj1111117 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var1111117 = (c11) obj1111117;
                        f11 f11Var11110 = f11VarA2;
                        String strD111111113 = c11Var1111117.d0();
                        xv1.e(strD111111113, "text(...)");
                        ArrayList arrayList111116 = arrayList2;
                        Locale locale116 = Locale.getDefault();
                        xv1.e(locale116, "getDefault(...)");
                        String lowerCase116 = strD111111113.toLowerCase(locale116);
                        xv1.e(lowerCase116, "toLowerCase(...)");
                        String strD111111114 = c11Var1111117.d0();
                        xv1.e(strD111111114, "text(...)");
                        arrayList3.add(new Genre(lowerCase116, strD111111114, null, 4, null));
                        f11VarA2 = f11Var11110;
                        arrayList2 = arrayList111116;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                } else {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj1111118 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var1111118 = (c11) obj1111118;
                        f11 f11Var11111 = f11VarA2;
                        String strD111111115 = c11Var1111118.d0();
                        xv1.e(strD111111115, "text(...)");
                        ArrayList arrayList111117 = arrayList2;
                        Locale locale117 = Locale.getDefault();
                        xv1.e(locale117, "getDefault(...)");
                        String lowerCase117 = strD111111115.toLowerCase(locale117);
                        xv1.e(lowerCase117, "toLowerCase(...)");
                        String strD111111116 = c11Var1111118.d0();
                        xv1.e(strD111111116, "text(...)");
                        arrayList3.add(new Genre(lowerCase117, strD111111116, null, 4, null));
                        f11VarA2 = f11Var11111;
                        arrayList2 = arrayList111117;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                }
                ArrayList arrayList111118 = arrayList2;
                ArrayList arrayList111119 = arrayList;
                if (tvShow4 != null) {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                } else {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                }
                if (tvShow4 != null) {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                } else {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                }
                String str11114 = strNormalizeImageUrl;
                if (tvShow4 != null) {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                } else {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                }
                String str11115 = strNormalizeImageUrl2;
                f11VarA3 = bx0Var.a0("#season-nav ul li a");
                xv1.e(f11VarA3, "select(...)");
                arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                size4 = f11VarA3.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj1111119 = f11VarA3.get(i4);
                    i4++;
                    c11 c11Var1111119 = (c11) obj1111119;
                    String strM14 = t00.m(c11Var1111119, "text(...)");
                    numK = j24.k(strM14);
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    SerienStreamProvider serienStreamProvider11115 = INSTANCE;
                    String strH11114 = c11Var1111119.h(str2);
                    xv1.e(strH11114, "attr(...)");
                    String seasonIdFromLink14 = serienStreamProvider11115.getSeasonIdFromLink(strH11114);
                    String strL14 = strM14.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                    if (tvShow4 != null) {
                        poster = null;
                    } else {
                        poster = null;
                    }
                    arrayList4.add(new Season(seasonIdFromLink14, iIntValue, strL14, poster, null, null, 48, null));
                }
                return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str11114, str11115, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList111118, arrayList111119, null, false, 198720, null);
                dDoubleValue = dG.doubleValue();
                str5 = str4;
                tvShow = tvShow3;
                str7 = str3;
                f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
                xv1.e(f11VarA0, "select(...)");
                arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                size = f11VarA0.size();
                i = 0;
                while (i < size) {
                    Object obj11111110 = f11VarA0.get(i);
                    i++;
                    c11 c11Var11111110 = (c11) obj11111110;
                    String strD111111117 = c11Var11111110.d0();
                    if (tvShow != null) {
                        people = null;
                    } else {
                        people = null;
                    }
                    SerienStreamProvider serienStreamProvider11116 = INSTANCE;
                    String strH11115 = c11Var11111110.h(str2);
                    xv1.e(strH11115, "attr(...)");
                    String tvShowIdFromLink119 = serienStreamProvider11116.getTvShowIdFromLink(strH11115);
                    xv1.c(strD111111117);
                    if (people != null) {
                        image = people.getImage();
                    } else {
                        image = null;
                    }
                    arrayList.add(new People(tvShowIdFromLink119, strD111111117, image, null, null, null, null, null, 248, null));
                }
                if (tvShow != null) {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                } else {
                    c11VarB1 = bx0Var.b0("span.description-text");
                    if (c11VarB1 != null) {
                        strD1 = c11VarB1.d0();
                    } else {
                        strD1 = null;
                    }
                    if (strD1 != null) {
                        str8 = strD1;
                    } else {
                        c11VarB2 = bx0Var.b0("div.series-description p");
                        if (c11VarB2 != null) {
                            strD1 = c11VarB2.d0();
                            str8 = strD1;
                        } else {
                            str8 = null;
                        }
                    }
                }
                if (tvShow != null) {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                } else {
                    c11VarB3 = bx0Var.b0("a.small.text-muted");
                    if (c11VarB3 != null) {
                        strD2 = c11VarB3.d0();
                    } else {
                        strD2 = null;
                    }
                    if (strD2 == null) {
                        str9 = "";
                    } else {
                        str9 = strD2;
                    }
                }
                if (tvShow != null) {
                    dDoubleValue = rating2.doubleValue();
                }
                if (tvShow != null) {
                    runtime = tvShow.getRuntime();
                } else {
                    runtime = null;
                }
                f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
                xv1.e(f11VarA1, "select(...)");
                arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                size2 = f11VarA1.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj11111111 = f11VarA1.get(i2);
                    i2++;
                    c11 c11Var11111111 = (c11) obj11111111;
                    f11 f11Var11112 = f11VarA1;
                    SerienStreamProvider serienStreamProvider11117 = INSTANCE;
                    TvShow tvShow110 = tvShow;
                    String strH11116 = c11Var11111111.h(str2);
                    xv1.e(strH11116, "attr(...)");
                    String tvShowIdFromLink1110 = serienStreamProvider11117.getTvShowIdFromLink(strH11116);
                    String strD111111118 = c11Var11111111.d0();
                    xv1.e(strD111111118, "text(...)");
                    arrayList2.add(new People(tvShowIdFromLink1110, strD111111118, null, null, null, null, null, null, 252, null));
                    f11VarA1 = f11Var11112;
                    tvShow = tvShow110;
                }
                tvShow4 = tvShow;
                if (tvShow4 != null) {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj11111112 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var11111112 = (c11) obj11111112;
                        f11 f11Var11113 = f11VarA2;
                        String strD111111119 = c11Var11111112.d0();
                        xv1.e(strD111111119, "text(...)");
                        ArrayList arrayList1111110 = arrayList2;
                        Locale locale118 = Locale.getDefault();
                        xv1.e(locale118, "getDefault(...)");
                        String lowerCase118 = strD111111119.toLowerCase(locale118);
                        xv1.e(lowerCase118, "toLowerCase(...)");
                        String strD1111111110 = c11Var11111112.d0();
                        xv1.e(strD1111111110, "text(...)");
                        arrayList3.add(new Genre(lowerCase118, strD1111111110, null, 4, null));
                        f11VarA2 = f11Var11113;
                        arrayList2 = arrayList1111110;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                } else {
                    f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                    xv1.e(f11VarA2, "select(...)");
                    arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                    size3 = f11VarA2.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj11111113 = f11VarA2.get(i3);
                        i3++;
                        c11 c11Var11111113 = (c11) obj11111113;
                        f11 f11Var11114 = f11VarA2;
                        String strD1111111111 = c11Var11111113.d0();
                        xv1.e(strD1111111111, "text(...)");
                        ArrayList arrayList1111111 = arrayList2;
                        Locale locale119 = Locale.getDefault();
                        xv1.e(locale119, "getDefault(...)");
                        String lowerCase119 = strD1111111111.toLowerCase(locale119);
                        xv1.e(lowerCase119, "toLowerCase(...)");
                        String strD1111111112 = c11Var11111113.d0();
                        xv1.e(strD1111111112, "text(...)");
                        arrayList3.add(new Genre(lowerCase119, strD1111111112, null, 4, null));
                        f11VarA2 = f11Var11114;
                        arrayList2 = arrayList1111111;
                        arrayList = arrayList;
                    }
                    list = arrayList3;
                }
                ArrayList arrayList1111112 = arrayList2;
                ArrayList arrayList1111113 = arrayList;
                if (tvShow4 != null) {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                } else {
                    c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                    if (c11VarB4 != null) {
                        strH2 = c11VarB4.h(str2);
                    } else {
                        strH2 = null;
                    }
                    if (strH2 == null) {
                        str10 = "";
                    } else {
                        str10 = strH2;
                    }
                }
                if (tvShow4 != null) {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                } else {
                    strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
                }
                String str11116 = strNormalizeImageUrl;
                if (tvShow4 != null) {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                } else {
                    strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
                }
                String str11117 = strNormalizeImageUrl2;
                f11VarA3 = bx0Var.a0("#season-nav ul li a");
                xv1.e(f11VarA3, "select(...)");
                arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
                size4 = f11VarA3.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj11111114 = f11VarA3.get(i4);
                    i4++;
                    c11 c11Var11111114 = (c11) obj11111114;
                    String strM15 = t00.m(c11Var11111114, "text(...)");
                    numK = j24.k(strM15);
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    SerienStreamProvider serienStreamProvider11118 = INSTANCE;
                    String strH11117 = c11Var11111114.h(str2);
                    xv1.e(strH11117, "attr(...)");
                    String seasonIdFromLink15 = serienStreamProvider11118.getSeasonIdFromLink(strH11117);
                    String strL15 = strM15.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                    if (tvShow4 != null) {
                        poster = null;
                    } else {
                        poster = null;
                    }
                    arrayList4.add(new Season(seasonIdFromLink15, iIntValue, strL15, poster, null, null, 48, null));
                }
                return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str11116, str11117, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList1111112, arrayList1111113, null, false, 198720, null);
            }
            str5 = str4;
            str7 = str3;
            dDoubleValue = 0.0d;
            f11VarA0 = bx0Var.a0(".series-group:contains(Besetzung) a");
            xv1.e(f11VarA0, "select(...)");
            arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            size = f11VarA0.size();
            i = 0;
            while (i < size) {
                Object obj11111115 = f11VarA0.get(i);
                i++;
                c11 c11Var11111115 = (c11) obj11111115;
                String strD1111111113 = c11Var11111115.d0();
                if (tvShow != null) {
                    people = null;
                } else {
                    people = null;
                }
                SerienStreamProvider serienStreamProvider11119 = INSTANCE;
                String strH11118 = c11Var11111115.h(str2);
                xv1.e(strH11118, "attr(...)");
                String tvShowIdFromLink1111 = serienStreamProvider11119.getTvShowIdFromLink(strH11118);
                xv1.c(strD1111111113);
                if (people != null) {
                    image = people.getImage();
                } else {
                    image = null;
                }
                arrayList.add(new People(tvShowIdFromLink1111, strD1111111113, image, null, null, null, null, null, 248, null));
            }
            if (tvShow != null) {
                c11VarB1 = bx0Var.b0("span.description-text");
                if (c11VarB1 != null) {
                    strD1 = c11VarB1.d0();
                } else {
                    strD1 = null;
                }
                if (strD1 != null) {
                    str8 = strD1;
                } else {
                    c11VarB2 = bx0Var.b0("div.series-description p");
                    if (c11VarB2 != null) {
                        strD1 = c11VarB2.d0();
                        str8 = strD1;
                    } else {
                        str8 = null;
                    }
                }
            } else {
                c11VarB1 = bx0Var.b0("span.description-text");
                if (c11VarB1 != null) {
                    strD1 = c11VarB1.d0();
                } else {
                    strD1 = null;
                }
                if (strD1 != null) {
                    str8 = strD1;
                } else {
                    c11VarB2 = bx0Var.b0("div.series-description p");
                    if (c11VarB2 != null) {
                        strD1 = c11VarB2.d0();
                        str8 = strD1;
                    } else {
                        str8 = null;
                    }
                }
            }
            if (tvShow != null) {
                c11VarB3 = bx0Var.b0("a.small.text-muted");
                if (c11VarB3 != null) {
                    strD2 = c11VarB3.d0();
                } else {
                    strD2 = null;
                }
                if (strD2 == null) {
                    str9 = "";
                } else {
                    str9 = strD2;
                }
            } else {
                c11VarB3 = bx0Var.b0("a.small.text-muted");
                if (c11VarB3 != null) {
                    strD2 = c11VarB3.d0();
                } else {
                    strD2 = null;
                }
                if (strD2 == null) {
                    str9 = "";
                } else {
                    str9 = strD2;
                }
            }
            if (tvShow != null) {
                dDoubleValue = rating2.doubleValue();
            }
            if (tvShow != null) {
                runtime = tvShow.getRuntime();
            } else {
                runtime = null;
            }
            f11VarA1 = bx0Var.a0(".series-group:contains(Regisseur) a");
            xv1.e(f11VarA1, "select(...)");
            arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
            size2 = f11VarA1.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj11111116 = f11VarA1.get(i2);
                i2++;
                c11 c11Var11111116 = (c11) obj11111116;
                f11 f11Var11115 = f11VarA1;
                SerienStreamProvider serienStreamProvider111110 = INSTANCE;
                TvShow tvShow111 = tvShow;
                String strH11119 = c11Var11111116.h(str2);
                xv1.e(strH11119, "attr(...)");
                String tvShowIdFromLink1112 = serienStreamProvider111110.getTvShowIdFromLink(strH11119);
                String strD1111111114 = c11Var11111116.d0();
                xv1.e(strD1111111114, "text(...)");
                arrayList2.add(new People(tvShowIdFromLink1112, strD1111111114, null, null, null, null, null, null, 252, null));
                f11VarA1 = f11Var11115;
                tvShow = tvShow111;
            }
            tvShow4 = tvShow;
            if (tvShow4 != null) {
                f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                xv1.e(f11VarA2, "select(...)");
                arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                size3 = f11VarA2.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj11111117 = f11VarA2.get(i3);
                    i3++;
                    c11 c11Var11111117 = (c11) obj11111117;
                    f11 f11Var11116 = f11VarA2;
                    String strD1111111115 = c11Var11111117.d0();
                    xv1.e(strD1111111115, "text(...)");
                    ArrayList arrayList1111114 = arrayList2;
                    Locale locale1110 = Locale.getDefault();
                    xv1.e(locale1110, "getDefault(...)");
                    String lowerCase1110 = strD1111111115.toLowerCase(locale1110);
                    xv1.e(lowerCase1110, "toLowerCase(...)");
                    String strD1111111116 = c11Var11111117.d0();
                    xv1.e(strD1111111116, "text(...)");
                    arrayList3.add(new Genre(lowerCase1110, strD1111111116, null, 4, null));
                    f11VarA2 = f11Var11116;
                    arrayList2 = arrayList1111114;
                    arrayList = arrayList;
                }
                list = arrayList3;
            } else {
                f11VarA2 = bx0Var.a0(".series-group:contains(Genre) a");
                xv1.e(f11VarA2, "select(...)");
                arrayList3 = new ArrayList(kc0.B(f11VarA2, 10));
                size3 = f11VarA2.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj11111118 = f11VarA2.get(i3);
                    i3++;
                    c11 c11Var11111118 = (c11) obj11111118;
                    f11 f11Var11117 = f11VarA2;
                    String strD1111111117 = c11Var11111118.d0();
                    xv1.e(strD1111111117, "text(...)");
                    ArrayList arrayList1111115 = arrayList2;
                    Locale locale1111 = Locale.getDefault();
                    xv1.e(locale1111, "getDefault(...)");
                    String lowerCase1111 = strD1111111117.toLowerCase(locale1111);
                    xv1.e(lowerCase1111, "toLowerCase(...)");
                    String strD1111111118 = c11Var11111118.d0();
                    xv1.e(strD1111111118, "text(...)");
                    arrayList3.add(new Genre(lowerCase1111, strD1111111118, null, 4, null));
                    f11VarA2 = f11Var11117;
                    arrayList2 = arrayList1111115;
                    arrayList = arrayList;
                }
                list = arrayList3;
            }
            ArrayList arrayList1111116 = arrayList2;
            ArrayList arrayList1111117 = arrayList;
            if (tvShow4 != null) {
                c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                if (c11VarB4 != null) {
                    strH2 = c11VarB4.h(str2);
                } else {
                    strH2 = null;
                }
                if (strH2 == null) {
                    str10 = "";
                } else {
                    str10 = strH2;
                }
            } else {
                c11VarB4 = bx0Var.b0("div[itemprop='trailer'] a");
                if (c11VarB4 != null) {
                    strH2 = c11VarB4.h(str2);
                } else {
                    strH2 = null;
                }
                if (strH2 == null) {
                    str10 = "";
                } else {
                    str10 = strH2;
                }
            }
            if (tvShow4 != null) {
                strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
            } else {
                strNormalizeImageUrl = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowPoster(bx0Var));
            }
            String str11118 = strNormalizeImageUrl;
            if (tvShow4 != null) {
                strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
            } else {
                strNormalizeImageUrl2 = serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractShowBanner(bx0Var));
            }
            String str11119 = strNormalizeImageUrl2;
            f11VarA3 = bx0Var.a0("#season-nav ul li a");
            xv1.e(f11VarA3, "select(...)");
            arrayList4 = new ArrayList(kc0.B(f11VarA3, 10));
            size4 = f11VarA3.size();
            i4 = 0;
            while (i4 < size4) {
                Object obj11111119 = f11VarA3.get(i4);
                i4++;
                c11 c11Var11111119 = (c11) obj11111119;
                String strM16 = t00.m(c11Var11111119, "text(...)");
                numK = j24.k(strM16);
                if (numK != null) {
                    iIntValue = numK.intValue();
                } else {
                    iIntValue = 0;
                }
                SerienStreamProvider serienStreamProvider111111 = INSTANCE;
                String strH111110 = c11Var11111119.h(str2);
                xv1.e(strH111110, "attr(...)");
                String seasonIdFromLink16 = serienStreamProvider111111.getSeasonIdFromLink(strH111110);
                String strL16 = strM16.equals("Filme") ? "Filme" : cd2.l(iIntValue, "Staffel ");
                if (tvShow4 != null) {
                    poster = null;
                } else {
                    poster = null;
                }
                arrayList4.add(new Season(seasonIdFromLink16, iIntValue, strL16, poster, null, null, 48, null));
            }
            return new TvShow(str7, str5, str8, str9, runtime, str10, null, new Double(dDoubleValue), str11118, str11119, tvShow4 != null ? tvShow4.getImdbId() : null, null, arrayList4, list, arrayList1111116, arrayList1111117, null, false, 198720, null);
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03931 c03931;
        SerienStreamProvider serienStreamProvider;
        if (qj0Var instanceof C03931) {
            c03931 = (C03931) qj0Var;
            int i2 = c03931.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03931.label = i2 - Integer.MIN_VALUE;
                serienStreamProvider = this;
            } else {
                serienStreamProvider = this;
                c03931 = serienStreamProvider.new C03931(qj0Var);
            }
        } else {
            serienStreamProvider = this;
            c03931 = serienStreamProvider.new C03931(qj0Var);
        }
        C03931 c03932 = c03931;
        Object allTvShows$default = c03932.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03932.label;
        if (i3 == 0) {
            o56.d(allTvShows$default);
            SerienStreamService service2 = serienStreamProvider.getService();
            c03932.label = 1;
            allTvShows$default = SerienStreamService.DefaultImpls.getAllTvShows$default(service2, i, null, c03932, 2, null);
            if (allTvShows$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(allTvShows$default);
        }
        f11 f11VarA0 = ((bx0) allTvShows$default).a0("div.search-results-list div.card.cover-card");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = f11VarA0.get(i5);
            i5++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a[href^=/serie/]");
            Object objD0 = null;
            String strH = c11VarB0 != null ? c11VarB0.h("href") : null;
            if (strH != null) {
                SerienStreamProvider serienStreamProvider2 = INSTANCE;
                String tvShowIdFromLink = serienStreamProvider2.getTvShowIdFromLink(strH);
                c11 c11VarB1 = c11Var.b0("h6.show-title");
                objD0 = c11VarB1 != null ? c11VarB1.d0() : null;
                if (objD0 == null) {
                    objD0 = "";
                }
                objD0 = new TvShow(tvShowIdFromLink, objD0, null, null, null, null, null, null, serienStreamProvider2.normalizeImageUrl(serienStreamProvider2.extractPoster(c11Var)), null, null, null, null, null, null, null, null, false, 261884, null);
            }
            if (objD0 != null) {
                arrayListU.add(objD0);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListU.size();
        while (i4 < size2) {
            Object obj2 = arrayListU.get(i4);
            i4++;
            if (hashSet.add(((TvShow) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract$default(Extractor.Companion, server.getId(), null, qj0Var, 2, null);
    }

    public final String normalizeImageUrl(String str) {
        if (str == null || c24.J(str)) {
            return null;
        }
        return k24.u(str, "http", false) ? str : sc0.f(c24.s0(currentBaseUrl(), '/'), "/", c24.S(str, "/"));
    }

    public final void reloadService() {
        service = null;
        serviceBaseUrl = null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r0 == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
    
        if (r0 == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object search(java.lang.String r35, int r36, defpackage.qj0<? super java.util.List<? extends com.streamflixreborn.streamflix.adapters.AppAdapter.Item>> r37) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.SerienStreamProvider.search(java.lang.String, int, qj0):java.lang.Object");
    }
}
