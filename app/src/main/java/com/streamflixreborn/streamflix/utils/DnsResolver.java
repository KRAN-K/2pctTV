package com.streamflixreborn.streamflix.utils;

import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.bq1;
import defpackage.cc;
import defpackage.cq1;
import defpackage.df1;
import defpackage.ic0;
import defpackage.t00;
import defpackage.tj2;
import defpackage.tt2;
import defpackage.u02;
import defpackage.ut2;
import defpackage.vp1;
import defpackage.wp1;
import defpackage.ww0;
import defpackage.xv1;
import defpackage.xw0;
import defpackage.yw0;
import java.net.InetAddress;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class DnsResolver implements xw0 {
    public static final DnsResolver INSTANCE;
    private static final String TAG = "DnsResolver";
    private static xw0 _internalDoh;
    private static String _url;
    private static ut2 client;
    private static final wp1 logging;
    private static final SSLContext sslContext;
    private static final TrustManager[] trustAllCerts;
    private static final X509TrustManager trustManager;

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.DnsResolver$lookup$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass1 extends u02 implements df1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.df1
        public final CharSequence invoke(InetAddress inetAddress) {
            xv1.f(inetAddress, TranslateLanguage.ITALIAN);
            String hostAddress = inetAddress.getHostAddress();
            return hostAddress == null ? "" : hostAddress;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.DnsResolver$lookup$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass2 extends u02 implements df1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // defpackage.df1
        public final CharSequence invoke(InetAddress inetAddress) {
            xv1.f(inetAddress, TranslateLanguage.ITALIAN);
            String hostAddress = inetAddress.getHostAddress();
            return hostAddress == null ? "" : hostAddress;
        }
    }

    static {
        DnsResolver dnsResolver = new DnsResolver();
        INSTANCE = dnsResolver;
        wp1 wp1Var = new wp1(vp1.j);
        wp1Var.c = 2;
        logging = wp1Var;
        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.streamflixreborn.streamflix.utils.DnsResolver$trustAllCerts$1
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
        trustAllCerts = trustManagerArr;
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        sslContext = sSLContext;
        TrustManager trustManager2 = trustManagerArr[0];
        xv1.d(trustManager2, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        X509TrustManager x509TrustManager = (X509TrustManager) trustManager2;
        trustManager = x509TrustManager;
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2Var.e(30L, timeUnit);
        tt2Var.b(30L, timeUnit);
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        xv1.e(socketFactory, "getSocketFactory(...)");
        tt2Var.f(socketFactory, x509TrustManager);
        tt2Var.d(new cc(1));
        tt2Var.c.add(wp1Var);
        client = new ut2(tt2Var);
        String dohProviderUrl = UserPreferences.INSTANCE.getDohProviderUrl();
        _url = dohProviderUrl;
        _internalDoh = dnsResolver.buildDoh(dohProviderUrl);
    }

    private DnsResolver() {
    }

    private final synchronized xw0 buildDoh(String str) {
        xw0 yw0Var;
        try {
            if (str.length() > 0) {
                try {
                    ut2 ut2Var = client;
                    xv1.f(ut2Var, "client");
                    bq1 bq1Var = new bq1();
                    bq1Var.f(null, str);
                    cq1 cq1VarC = bq1Var.c();
                    tt2 tt2VarA = ut2Var.a();
                    tj2 tj2Var = yw0.e;
                    tt2VarA.c(xw0.a);
                    yw0Var = new yw0(new ut2(tt2VarA), cq1VarC, true);
                } catch (Exception e) {
                    Log.e(TAG, "Error building DoH for " + str + ", falling back to SYSTEM: " + e.getMessage());
                    yw0Var = xw0.a;
                }
            } else {
                yw0Var = xw0.a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return yw0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean client$lambda$1(String str, SSLSession sSLSession) {
        return true;
    }

    @Override // defpackage.xw0
    public List<InetAddress> lookup(String str) throws Exception {
        xv1.f(str, "hostname");
        String str2 = _url.length() == 0 ? "SYSTEM" : _url;
        try {
            List<InetAddress> listLookup = _internalDoh.lookup(str);
            ic0.a0(listLookup, null, null, null, AnonymousClass1.INSTANCE, 31);
            return listLookup;
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sbT = t00.t("Failed to resolve ", str, " with ", str2, ": ");
            sbT.append(message);
            Log.e(TAG, sbT.toString());
            xw0 xw0Var = _internalDoh;
            ww0 ww0Var = xw0.a;
            if (xw0Var == ww0Var) {
                throw e;
            }
            List<InetAddress> listLookup2 = ww0Var.lookup(str);
            ic0.a0(listLookup2, null, null, null, AnonymousClass2.INSTANCE, 31);
            return listLookup2;
        }
    }

    public final synchronized void setDnsUrl(String str) {
        xv1.f(str, "newUrl");
        if (!str.equals(_url)) {
            _url = str;
            _internalDoh = buildDoh(str);
        }
    }

    public final xw0 getDoh() {
        return this;
    }
}
